package com.xored.xsp.model;

import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import com.xored.xsp.exception.FileNotFoundParserException;
import com.xored.xsp.exception.InvalidFileFormatParserException;
import com.xored.xsp.exception.NotImplementedException;
import com.xored.xsp.exception.OperationNotPermitted;
import com.xored.xsp.exception.RuntimeParserException;
import com.xored.xsp.expression.Expression;
import com.xored.xsp.expression.ReferenceExpression;
import com.xored.xsp.expression.ComplexExpression;
import com.xored.xsp.model.cell.Cell;
import com.xored.xsp.model.cell.CellAddress;
import com.xored.xsp.model.cell.CellType;
import com.xored.xsp.tree.Tree;
import com.xored.xsp.tree.TreeNode;
import com.xored.xsp.tree.processors.CellRefFinder;
import com.xored.xsp.tree.processors.CellRefFinderAll;
import com.xored.xsp.tree.processors.ExpressionValidator;
import com.xored.xsp.tree.processors.OperatorAgregator;
import com.xored.xsp.utils.NumberUtils;

public class Sheet {
	private int mHeight;
	private int mWidth;
	private Cell[][] mCells;
	private ComplexExpression[][] mExpressions;

	public Sheet() {
		mHeight = 0;
		mWidth = 0;
	}

	public Sheet(int height, int width) {
		mHeight = height;
		mWidth = width;
		mCells = new Cell[height][width];
	}

	public void Set(int height, int width, Cell cell) {
		mCells[height][width] = cell;
	}

	public Cell Get(int height, int width) {
		return mCells[height][width];
	}

	public ComplexExpression getExpression(int row, int column) {
		return mExpressions[row][column];
	}

	public static Sheet read(File file) throws RuntimeParserException {

		Parser parser = new Parser(file);
		parser.setColumnDelimiter("\t");
		parser.setRowDelimiter("\n");

		try {
			return parser.parse();
		} catch (FileNotFoundParserException e) {
			throw new RuntimeParserException();
		} catch (RuntimeParserException e) {
			throw new RuntimeParserException();
		} catch (InvalidFileFormatParserException e) {
			throw new RuntimeParserException();
		} catch (NumberFormatException e) {
			throw new RuntimeParserException("Error. Invalid file format.");
		}
	}

	public void execute() throws Exception {
		Expression[][] expressions = buildExpressions();
		Tree<Expression>[][] trees = buildExpressionTrees(expressions);

		for (int i = 0; i < mHeight; i++) {
			for (int j = 0; j < mWidth; j++) {

				Tree<Expression> tree = trees[i][j];

				// check if formula contains reference on another cells
				CellRefFinder processor = new CellRefFinder();
				tree.TraverseDown(processor);

				boolean recurtion = false;

				while (!processor.processed) {
					TreeNode<Expression> node = processor.node;
					CellAddress ref = processor.ref;

					// get all dependent cells
					ArrayList<Expression> exprs = GetDependentExpressions(node);
					@SuppressWarnings("unchecked")
					Tree<Expression> expr = (Tree<Expression>) trees[ref.getRowIndex() - 1][ref.getColumnIndex()]
							.clone();

					// check circular reference
					recurtion = checkCircularReference(exprs, expr);

					// if true -- expression can't be calculate
					if (recurtion) {
						break;
					}

					// replace cell reference by value
					tree = tree.merge(processor.node, expr.getRoot());

					processor = new CellRefFinder();
					tree.TraverseDown(processor);
				}

				// validate operation
				ExpressionValidator validator = new ExpressionValidator();
				tree.TraverseDown(validator);

				String processedValue = null;
				Expression expr = tree.getRoot().getValue();

				// calculate expression
				if (recurtion) {
					processedValue = "#error";
				} else if (validator.invalid) {
					processedValue = "#inval";
				} else if (expr.isAtomar() && expr.getType() == CellType.Nothing) {
					processedValue = "null";
				} else if (!recurtion && !validator.invalid) {
					processedValue = calculateExpression(tree);
				}

				System.out.print(processedValue);
				System.out.print("\t");

				if (j == mWidth - 1) {
					System.out.println();
				}
			}
		}
	}

	private boolean checkCircularReference(ArrayList<Expression> exprs, Tree<Expression> expr)
			throws OperationNotPermitted, NotImplementedException {
		CellRefFinderAll refFinder = new CellRefFinderAll();
		expr.TraverseDown(refFinder);

		if (!Collections.disjoint(exprs, refFinder.nodes)) {
			return true;
		}

		return false;
	}

	private ArrayList<Expression> GetDependentExpressions(TreeNode<Expression> node) {
		ArrayList<Expression> exprs = new ArrayList<>();

		while (node != null && node.getValue() instanceof ReferenceExpression) {
			exprs.add(node.getValue());
			node = node.getParent();
		}
		return exprs;
	}

	private Expression[][] buildExpressions() throws Exception {
		Expression[][] expressions = new Expression[mHeight][mWidth];

		for (int i = 0; i < mHeight; i++) {
			for (int j = 0; j < mWidth; j++) {
				String expression = mCells[i][j].getValue();

				if (expression == null || expression.length() == 0) {
					expressions[i][j] = new Expression(CellType.Nothing);
				} else if (expression.startsWith("=")) {
					expressions[i][j] = parserExpression(expression);
				} else if (expression.startsWith("\'")) {
					expressions[i][j] = new Expression(expression);
				} else if (NumberUtils.isNumeric(expression)) {
					expressions[i][j] = new Expression(Integer.parseInt(expression));
				}
			}
		}

		return expressions;
	}

	private String calculateExpression(Tree<Expression> tree) throws OperationNotPermitted, NotImplementedException {

		Expression expr = tree.getRoot().getValue();

		if (expr.isAtomar() && expr.getType() == CellType.Text) {
			return expr.getValue().substring(1);
		} else {

			OperatorAgregator agregator = new OperatorAgregator();
			tree.TraverseDown(agregator);

			int iteration = 0;

			for (int index : agregator.order) {
				index -= iteration;

				double a = agregator.operands.get(index - 1);
				double b = agregator.operands.get(index);
				double r = 0;

				switch (agregator.operations.get(0)) {
				case Add:
					r = a + b;
					break;
				case Multiply:
					r = a * b;
					break;
				case Minus:
					r = a - b;
					break;
				case Divide:
					r = a / b;
					break;
				}

				agregator.operands.remove(index - 1);
				agregator.operands.remove(index - 1);
				agregator.operations.remove(0);

				agregator.operands.add(index - 1, r);
				iteration++;
			}

			return agregator.operands.get(0).toString();
		}
	}

	private Tree<Expression>[][] buildExpressionTrees(Expression[][] expressions) {
		@SuppressWarnings("unchecked")
		Tree<Expression>[][] trees = (Tree<Expression>[][]) Array.newInstance(new Tree<Expression>().getClass(), mHeight, mWidth);

		for (int n = 0; n < mHeight; n++) {
			for (int m = 0; m < mWidth; m++) {
				trees[n][m] = expressions[n][m].buildExpressionTree();
			}
		}
		return trees;
	}

	private Expression parserExpression(String expression) throws Exception {
		// method algorithm for sample
		// "= A1 + B1 * C1 / 5";
		
		// phase (I)
		// operands A1 B1 C1 5
		// operations + * /
		// execution order 3 1 2

		// (II)
		// A1 x 5
		// + /
		// 2 1

		// (III)
		// A1 y
		// +
		// 1

		// (IV)
		// z
		
		String[] terms = expression.substring(1, expression.length()).replace(" ", "").split("[+*-/]");

		ArrayList<Expression> operands = new ArrayList<Expression>();
		ArrayList<OperationType> operations = new ArrayList<>();

		for (int k = 0; k < expression.length(); k++) {
			switch (expression.charAt(k)) {
			case '+':
				operations.add(OperationType.Add);
				break;
			case '-':
				operations.add(OperationType.Minus);
				break;
			case '*':
				operations.add(OperationType.Multiply);
				break;
			case '/':
				operations.add(OperationType.Divide);
				break;
			}
		}

		for (String term : terms) {
			Expression ref;

			if (term.startsWith("\'")) {
				ref = new Expression(CellType.Text, term);
			} else if (NumberUtils.isNumeric(term)) {
				ref = new Expression(CellType.Number, term);
			} else {
				ref = new ReferenceExpression(term);
			}

			operands.add(ref);
		}

		ArrayList<OperationType> firstOrderOperations = new ArrayList<OperationType>(
				Arrays.asList(OperationType.Multiply, OperationType.Divide));

		while (operations.size() > 0) {

			int index = 0;

			if (!Collections.disjoint(operations, firstOrderOperations)) {
				int indexA = operations.indexOf(firstOrderOperations.get(0));
				int indexB = operations.indexOf(firstOrderOperations.get(1));

				index = Math.min(indexA == -1 ? Integer.MAX_VALUE : indexA, indexB == -1 ? Integer.MAX_VALUE : indexB);
			}

			OperationType operation = operations.get(index);
			Expression operandA = operands.get(index);
			Expression operandB = operands.get(index + 1);

			ComplexExpression expr = new ComplexExpression(operandA, operandB, operation);
			operands.remove(index);
			operands.remove(index);
			operations.remove(index);

			operands.add(index, expr);
		}

		return operands.get(0);
	}
}
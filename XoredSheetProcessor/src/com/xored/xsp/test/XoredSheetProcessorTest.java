package com.xored.xsp.test;

import static org.junit.Assert.*;

import org.junit.Test;

import com.xored.xsp.exception.NotImplementedException;
import com.xored.xsp.exception.OperationNotPermitted;
import com.xored.xsp.expression.ReferenceExpression;
import com.xored.xsp.model.OperationType;
import com.xored.xsp.expression.ComplexExpression;
import com.xored.xsp.expression.Expression;
import com.xored.xsp.tree.Tree;
import com.xored.xsp.tree.TreeNode;
import com.xored.xsp.tree.processors.CellRefFinder;
import com.xored.xsp.tree.processors.NodeProcessorBase;

public class XoredSheetProcessorTest {

	@Test
	public void testCellRefComparation() {
		try {
			ReferenceExpression refA = new ReferenceExpression("A1");
			ReferenceExpression refB = new ReferenceExpression("A3");
			
			if (refA == refB){
				fail();
			}

		} catch (Exception e) {
			fail("Test throw exception.");
		}
	}

	@Test
	public void testTreeNodeComparation() {
		try {
			ComplexExpression expressionA = new ComplexExpression(new Expression(1), new ReferenceExpression("A2"), OperationType.Add);
			ComplexExpression expressionB = new ComplexExpression(new Expression(2), new ReferenceExpression("A2"), OperationType.Add);

			Tree<Expression> treeA = buildExpressionTree(expressionA);
			Tree<Expression> treeB = buildExpressionTree(expressionB);
						
			if (treeA.equals(treeB)){
				fail();
			}

		} catch (Exception e) {
			fail("Test throw exception.");
		}
	}

	
	@Test
	public void testExpressionComparation() {
		try {
			ComplexExpression expressionA = new ComplexExpression(new Expression(1), new ReferenceExpression("A2"), OperationType.Add);
			ComplexExpression expressionB = new ComplexExpression(new Expression(1), new ReferenceExpression("A3"), OperationType.Add);
			
			if (expressionA.equals(expressionB)){
				fail();
			}

		} catch (Exception e) {
			fail("Test throw exception.");
		}
	}
		
	@Test
	public void testTreeMerge() {
		try {
			ComplexExpression expressionAdd = new ComplexExpression(new Expression(1), new ReferenceExpression("A2"), OperationType.Add);
			Expression expressionA2 = new Expression(7);

			Tree<Expression> treeAdd = buildExpressionTree(expressionAdd);
			Tree<Expression> treeA2 = buildExpressionTree(expressionA2);

			printTree(treeAdd);
			printTree(treeA2);

			CellRefFinder processor = new CellRefFinder();
			treeAdd.TraverseDown(processor);

			Tree<Expression> treeMerged = treeAdd.merge(buildExpressionTree(new ReferenceExpression("A2")).getRoot(), treeA2.getRoot()); 
			printTree(treeMerged);

		} catch (Exception e) {
			fail("Test throw exception.");
		}
	}

	private void printTree(Tree<Expression> tree) throws OperationNotPermitted, NotImplementedException {
		tree.TraverseDown(new NodeProcessorBase<Expression>() {

			@Override
			public boolean process(TreeNode<Expression> node) throws OperationNotPermitted, NotImplementedException {
				// TODO Auto-generated method stub
				System.out.println(node.getValue());
				return false;
			}

			@Override
			public boolean process(Expression value) throws OperationNotPermitted, NotImplementedException {
				return false;
			}
		});

		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>");
	}

	private Tree<Expression> buildExpressionTree(ComplexExpression expression) {
		Tree<Expression> expressionTree = new Tree<Expression>();
		TreeNode<Expression> root = expressionTree.getRoot();

		Expression operandA = expression.getOperandA();
		Expression operandB = expression.getOperandB();

		OperationType operation = expression.GetOperation();
		expression = new ComplexExpression(operation);
		root.setValue(expression);

		root.addChild(buildExpressionTree(operandA).getRoot());
		root.addChild(buildExpressionTree(operandB).getRoot());

		return expressionTree;
	}
	
	private Tree<Expression> buildExpressionTree(ReferenceExpression expression) {
		Tree<Expression> expressionTree = new Tree<Expression>();
		TreeNode<Expression> root = expressionTree.getRoot();

		root.setValue(expression);
		return expressionTree;
	}
	
	private Tree<Expression> buildExpressionTree(Expression expression) {
		Tree<Expression> expressionTree = new Tree<Expression>();
		TreeNode<Expression> root = expressionTree.getRoot();

		root.setValue(expression);
		return expressionTree;
	}

}

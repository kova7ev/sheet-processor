package com.xored.xsp.expression;

import com.xored.xsp.model.OperationType;
import com.xored.xsp.model.cell.CellValue;
import com.xored.xsp.tree.Tree;
import com.xored.xsp.tree.TreeNode;

public class ComplexExpression extends Expression {
	
	protected Expression mOperandA;
	protected Expression mOperandB;
	protected OperationType mOperation;

	public ComplexExpression() {
	}

	public ComplexExpression(OperationType operation) {
		mOperation = operation;
	}

	public ComplexExpression(Expression operandA, Expression operandB, OperationType operation) {
		mOperandA = operandA;
		mOperandB = operandB;
		mOperation = operation;
	}
	
	public boolean isAtomar(){
		return false;
	}
	
	public Expression getOperandA() {
		return mOperandA;
	}

	public Expression getOperandB() {
		return mOperandB;
	}

	public OperationType GetOperation() {
		return mOperation;
	}

	public void SetOperation(OperationType operation) {
		mOperation = operation;
	}
	
	public Tree<Expression> buildExpressionTree() {
		Tree<Expression> expressionTree = new Tree<Expression>();
		TreeNode<Expression> root = expressionTree.getRoot();

		Expression operandA = getOperandA();
		Expression operandB = getOperandB();

		OperationType operation = GetOperation();
		ComplexExpression expression = new ComplexExpression(operation);
		root.setValue(expression);

		root.addChild(operandA.buildExpressionTree().getRoot());
		root.addChild(operandB.buildExpressionTree().getRoot());

		return expressionTree;
	}

	@Override
	public String toString() {
		if (mOperandA != null && mOperandB != null) {
			return String.format("(%s %s %s)", mOperandA, mOperation, mOperandB);
		} else if (mValue != null) {
			return mValue.toString();
		} else if (mOperation != null) {
			return mOperation.toString();
		}

		return super.toString();
	}

	@Override
	public Object clone() {
		ComplexExpression expression = new ComplexExpression();

		if (mValue != null) {
			expression.mValue = (CellValue) mValue.clone();
		}
		if (mOperandA != null) {
			expression.mOperandA = (Expression) mOperandA.clone();
		}
		if (mOperandB != null) {
			expression.mOperandB = (Expression) mOperandB.clone();
		}
		expression.mOperation = mOperation;

		return expression;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof ComplexExpression) {
			ComplexExpression expr = (ComplexExpression) obj;

			if (mValue != null && expr.mValue != null && !mValue.equals(expr.mValue)) {
				return false;
			}
			if (mOperandA != null && expr.mOperandA != null && !mOperandA.equals(expr.mOperandA)) {
				return false;
			}
			if (mOperandB != null && expr.mOperandB != null && !mOperandB.equals(expr.mOperandB)) {
				return false;
			}
			if (mOperation != expr.mOperation) {
				return false;
			}
			
			return true;

		}
		return false;
	}
}
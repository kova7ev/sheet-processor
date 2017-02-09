package com.xored.xsp.expression;

import com.xored.xsp.model.cell.CellType;
import com.xored.xsp.model.cell.CellValue;
import com.xored.xsp.tree.Tree;
import com.xored.xsp.tree.TreeNode;

public class Expression implements com.xored.xsp.tree.Cloneable{
	protected CellValue mValue;

	public Expression(){
		
	}
	
	public Expression(int value) {
		mValue = new CellValue(CellType.Number, Integer.toString(value));
	}

	public Expression(String value) {
		mValue = new CellValue(CellType.Text, value);
	}

	public Expression(CellType type, String value) {
		mValue = new CellValue(type, value);
	}
	
	public Expression(CellType type) {
		mValue = new CellValue(type);
	}
	
	public boolean isAtomar(){
		return true;
	}
	
	public String getValue() {
		return mValue.getValue();
	}

	public CellType getType() {
		return mValue.getType();
	}
	
	public Tree<Expression> buildExpressionTree() {
		Tree<Expression> expressionTree = new Tree<Expression>();
		TreeNode<Expression> root = expressionTree.getRoot();

		root.setValue(this);
		return expressionTree;
	}
	
	@Override
	public String toString() {
		if (mValue.getType() == CellType.Nothing){
			return "nothing";
		}
		
		return mValue.getValue();
	}
	
	@Override
	public Object clone() {
		Expression expression = new Expression();

		if (mValue != null) {
			expression.mValue = (CellValue) mValue.clone();
		}
		
		return expression;
	}
}
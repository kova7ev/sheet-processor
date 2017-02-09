package com.xored.xsp.expression;

import com.xored.xsp.model.cell.CellAddress;
import com.xored.xsp.tree.Tree;
import com.xored.xsp.tree.TreeNode;

public class ReferenceExpression extends Expression {
	private CellAddress mAddress;
	
	public ReferenceExpression() {
	}
	
	public ReferenceExpression(String address) throws Exception {
		mAddress = new CellAddress(address);
	}
	
	public CellAddress getAddress(){
		return mAddress;
	}
	
	public boolean isAtomar(){
		return false;
	}
	
	public Tree<Expression> buildExpressionTree() {
		Tree<Expression> expressionTree = new Tree<Expression>();
		TreeNode<Expression> root = expressionTree.getRoot();

		root.setValue(this);
		return expressionTree;
	}
	
	@Override
	public String toString() {
		if (mAddress != null){
			return mAddress.getAddress();
		}
		return super.toString();
	}
	
	@Override
	public boolean equals(Object obj) {
		if (obj instanceof ReferenceExpression) {
			ReferenceExpression refA = (ReferenceExpression) this;
			ReferenceExpression refB = (ReferenceExpression) obj;

			if (!refA.getAddress().equals(refB.getAddress())) {
				return false;
			}

			return true;

		}
		return false;
	}
	
	@Override
	public Object clone() {
		ReferenceExpression ref = new ReferenceExpression();
		
		if (mAddress != null){
			ref.mAddress = (CellAddress) mAddress.clone();
		}
		
		return ref;
	}
}
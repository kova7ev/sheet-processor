package com.xored.xsp.tree.processors;

import com.xored.xsp.exception.NotImplementedException;
import com.xored.xsp.exception.OperationNotPermitted;
import com.xored.xsp.expression.ReferenceExpression;
import com.xored.xsp.expression.Expression;
import com.xored.xsp.model.cell.CellAddress;
import com.xored.xsp.tree.TreeNode;

public class CellRefFinder extends NodeProcessorBase<Expression> {
	public boolean processed = true;
	public TreeNode<Expression> node;
	public CellAddress ref;

	@Override
	public boolean process(Expression value) throws OperationNotPermitted, NotImplementedException {
		return false;
	}

	@Override
	public boolean process(TreeNode<Expression> n)
			throws OperationNotPermitted, NotImplementedException {
		Expression value = n.getValue(); 
		
		if (processed && value instanceof ReferenceExpression) {
			processed = false;
			node = n;
			ref = ((ReferenceExpression)value).getAddress();
		}
		
		return false;
	}
}
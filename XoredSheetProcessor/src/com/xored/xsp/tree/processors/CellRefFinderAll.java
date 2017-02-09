package com.xored.xsp.tree.processors;

import java.util.ArrayList;

import com.xored.xsp.exception.NotImplementedException;
import com.xored.xsp.exception.OperationNotPermitted;
import com.xored.xsp.expression.ReferenceExpression;
import com.xored.xsp.expression.Expression;
import com.xored.xsp.tree.TreeNode;

public class CellRefFinderAll extends NodeProcessorBase<Expression> {
	public ArrayList<ReferenceExpression> nodes = new ArrayList<>();
	
	@Override
	public boolean process(Expression value) throws OperationNotPermitted, NotImplementedException {
		return false;
	}

	@Override
	public boolean process(TreeNode<Expression> n)
			throws OperationNotPermitted, NotImplementedException {
		Expression value = n.getValue(); 
		
		if (value instanceof ReferenceExpression) {
			nodes.add((ReferenceExpression) value);
		}
		
		return false;
	}
}
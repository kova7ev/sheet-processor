package com.xored.xsp.tree.processors;

import com.xored.xsp.exception.NotImplementedException;
import com.xored.xsp.exception.OperationNotPermitted;
import com.xored.xsp.expression.Expression;
import com.xored.xsp.model.cell.CellType;
import com.xored.xsp.tree.TreeNode;

public class ExpressionValidator extends NodeProcessorBase<Expression> {
	public boolean invalid = false;
	
	@Override
	public boolean process(Expression value) throws OperationNotPermitted, NotImplementedException {
		return false;
	}

	@Override
	public boolean process(TreeNode<Expression> node) throws OperationNotPermitted, NotImplementedException {
				
		for (TreeNode<Expression> child : node.getChilds()){
			Expression value = child.getValue();
			if (value.isAtomar() && value.getType() != CellType.Number){
				invalid = true;
				break;
			}
		}
		
		return invalid;
	}

}

package com.xored.xsp.tree.processors;

import java.util.ArrayList;

import com.xored.xsp.exception.NotImplementedException;
import com.xored.xsp.exception.OperationNotPermitted;
import com.xored.xsp.expression.Expression;
import com.xored.xsp.model.OperationType;
import com.xored.xsp.tree.TreeNode;
import com.xored.xsp.utils.NumberUtils;

public class OperatorAgregator extends NodeProcessorBase<Expression> {
	public ArrayList<Double> operands = new ArrayList<>();
	public ArrayList<OperationType> operations = new ArrayList<>();
	public ArrayList<Integer> order = new ArrayList<>();

	@Override
	public boolean process(TreeNode<Expression> node)
			throws OperationNotPermitted, NotImplementedException {
		String term = node.getValue().toString();

		if (NumberUtils.isNumeric(term)) {
			operands.add(Double.parseDouble(term));
		} else {
			operations.add(OperationType.valueOf(term));
			order.add(operands.size() - 1);
		}
		
		return false;
	}

	@Override
	public boolean process(Expression value) throws OperationNotPermitted, NotImplementedException {
		return false;
	}
}
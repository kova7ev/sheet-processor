package com.xored.xsp.tree.processors;

import com.xored.xsp.exception.NotImplementedException;
import com.xored.xsp.exception.OperationNotPermitted;
import com.xored.xsp.tree.Cloneable;
import com.xored.xsp.tree.TreeNode;

public interface NodeProcessor<T extends Cloneable> {
	public boolean process(T value) throws OperationNotPermitted, NotImplementedException;
	public boolean process(TreeNode<T> node) throws OperationNotPermitted, NotImplementedException;
}
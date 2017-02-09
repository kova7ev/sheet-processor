package com.xored.xsp.tree.processors;

import java.util.ArrayList;
import java.util.List;

import com.xored.xsp.exception.OperationNotPermitted;
import com.xored.xsp.tree.Cloneable;
import com.xored.xsp.tree.TreeNode;

public class FindLeafsProcessor<T extends Cloneable> extends NodeProcessorBase<T> {
	private List<TreeNode<T>> mLeafs;
	
	public FindLeafsProcessor() {
		mLeafs = new ArrayList<TreeNode<T>>();
	}
	
	public List<TreeNode<T>> getLeafs(){
		return mLeafs;
	}

	@Override
	public boolean process(T value) throws OperationNotPermitted {
		return false;
	}
	
	@Override
	public boolean process(TreeNode<T> node) throws OperationNotPermitted {
		if (node.getChilds().size() == 0){
			mLeafs.add(node);
		}
		
		return false;
	}
}

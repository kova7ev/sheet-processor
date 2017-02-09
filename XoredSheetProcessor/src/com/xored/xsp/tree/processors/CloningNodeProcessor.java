package com.xored.xsp.tree.processors;

import com.xored.xsp.exception.OperationNotPermitted;
import com.xored.xsp.tree.Cloneable;
import com.xored.xsp.tree.Tree;
import com.xored.xsp.tree.TreeNode;

public class CloningNodeProcessor<T extends Cloneable> extends NodeProcessorBase<T> {
	public TreeNode<T> treeNode = new TreeNode<T>();
	
	public Tree<T> getTree(){
		return new Tree<T>(treeNode);
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public boolean process(T value) throws OperationNotPermitted {
		return false;
	}

	@Override
	public boolean process(TreeNode<T> node) throws OperationNotPermitted {
		for (TreeNode<T> child : node.getChilds()){
			treeNode.addChild(child);
		}
		
		TreeNode<T> n = (TreeNode<T>) node.clone();

		treeNode.addChild(n);
		treeNode = n;
		
		for (TreeNode<T> child : node.getChilds()){
			process(child);
		}
		
		return false;
	}
}
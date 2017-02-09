package com.xored.xsp.tree.processors;

import com.xored.xsp.tree.Cloneable;
import com.xored.xsp.tree.TreeNode;

public abstract class NodeProcessorBase<T extends Cloneable> implements NodeProcessor<T>{
	private TreeNode<T> mNode;
	
	public TreeNode<T> getNode(){
		return mNode;
	}
	
	public void setNode(TreeNode<T> node){
		mNode = node;
	}
}

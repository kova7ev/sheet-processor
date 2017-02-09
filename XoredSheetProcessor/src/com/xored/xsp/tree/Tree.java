package com.xored.xsp.tree;

import java.util.List;

import com.xored.xsp.exception.NotImplementedException;
import com.xored.xsp.exception.OperationNotPermitted;
import com.xored.xsp.tree.processors.FindLeafsProcessor;
import com.xored.xsp.tree.processors.NodeProcessorBase;

public class Tree<T extends Cloneable> {
	private TreeNode<T> mTree;

	public Tree() {
		mTree = new TreeNode<T>();
	}
	
	public Tree(TreeNode<T> node) {
		mTree = node;
	}

	public TreeNode<T> getRoot() {
		TreeNode<T> node = mTree;
		TreeNode<T> parent = node.getParent();

		while (parent != null) {
			node = parent;
			parent = node.getParent();
		}
		return node;
	}
	
	public TreeNode<T> getNode(){
		return mTree;
	}
	
	public List<TreeNode<T>> getChilds(){
		return mTree.getChilds();
	}
	
	public List<TreeNode<T>> getLeafs(){
		FindLeafsProcessor processor = new FindLeafsProcessor();
		
		try {
			TraverseDown(processor);
		} catch (OperationNotPermitted e) {
			e.printStackTrace();
		}catch (NotImplementedException e) {
			e.printStackTrace();
		}
		
		return processor.getLeafs();
	}

	private boolean mStopFlag;
	
	public void TraverseDown(NodeProcessorBase<T> nodeProcessor)
			throws OperationNotPermitted, NotImplementedException {
		TreeNode<T> node = nodeProcessor.getNode();
		
		if (node == null){
			node = getRoot();
		}
		
		TraverseDown(node, nodeProcessor);
	}

	public void TraverseDown(TreeNode<T> node, NodeProcessorBase<T> nodeProcessor)
			throws OperationNotPermitted, NotImplementedException {
		
		for (int i = 0; i < node.getChilds().size(); i++){
			TreeNode<T> child = node.getChilds().get(i);
			TraverseDown(child, nodeProcessor);
		}

		T value = node.getValue();
		if (value != null) {
			if (nodeProcessor.process(value)){
				return;
			}
			
			if (nodeProcessor.process(node)){
				return;
			}
		}
	}
	
	@Override
	public Object clone() {
		return new Tree<T>((TreeNode<T>) getRoot().clone());
	}
	
	
	
	public Tree<T> merge(TreeNode<T> nodeSrc, TreeNode<T> node) {
		return new Tree<T>((TreeNode<T>) getRoot().merge(nodeSrc, node));
	}
	
	@Override
	public boolean equals(Object node) {
		Tree<T> tree = (Tree<T>) node;
		
		return getRoot().equals(tree.getRoot());
	}
}
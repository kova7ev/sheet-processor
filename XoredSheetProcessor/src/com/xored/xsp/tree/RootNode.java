package com.xored.xsp.tree;

public class RootNode<T extends Cloneable> extends TreeNode<T> {

	public RootNode() {
	}

	public RootNode(TreeNode<T> node) {
		super(node);
	}

	public T getValue() {
		return null;
	}

	public TreeNode<T> getParent() {
		return null;
	}
}
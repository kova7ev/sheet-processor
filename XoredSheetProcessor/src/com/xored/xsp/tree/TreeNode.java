package com.xored.xsp.tree;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TreeNode<T extends Cloneable> implements Cloneable {
	private List<TreeNode<T>> mChilds;
	private TreeNode<T> mParent;
	private T mValue;
	private UUID mId;

	public TreeNode() {
		mChilds = new ArrayList<TreeNode<T>>();
		mId = UUID.randomUUID();
	}

	public TreeNode(T value) {
		this();
		mValue = value;
	}

	public TreeNode(TreeNode<T> child) {
		this();
		addChild(child);
	}

	public UUID getId() {
		return mId;
	}

	public boolean isLeaf() {
		return getChilds().size() == 0;
	}

	public List<TreeNode<T>> getChilds() {
		return mChilds;
	}

	public T getValue() {
		return mValue;
	}

	public void setValue(T value) {
		mValue = value;
	}

	public TreeNode<T> getParent() {
		return mParent;
	}

	public void setParent(TreeNode<T> parent) {
		mParent = parent;
	}

	public void addChild(TreeNode<T> node) {
		mChilds.add(node);
		node.setParent(this);
	}

	public void addChild(TreeNode<T> node, int index) {
		mChilds.add(index, node);
		node.setParent(this);
	}

	public void clear() {
		mChilds.clear();
	}

	public void removeChild(int index) {
		mChilds.remove(index);
	}

	public int removeChildById(UUID id) {
		// for (TreeNode<T> node : mChilds){
		// if (node.getId() == id){
		// mChilds.remove(node);
		// }
		// }

		for (int i = 0; i < mChilds.size(); i++) {
			TreeNode<T> node = mChilds.get(i);
			if (node.getId() == id) {
				mChilds.remove(node);
				return i;
			}
		}

		return -1;

		// TODO Auto-generated method stub

	}

	public void addChilds(List<TreeNode<T>> childs) {
		for (TreeNode<T> child : childs) {
			addChild(child);
		}
	}

	@Override
	public Object clone() {
		TreeNode<T> node = new TreeNode<>();
		node.mValue = (T) mValue.clone();

		for (TreeNode<T> n : mChilds) {
			node.addChild((TreeNode<T>) n.clone());
		}

		return node;
	}

	public TreeNode<T> merge(TreeNode<T> treeSrc, TreeNode<T> tree) {
		TreeNode<T> node = new TreeNode<>();
		node.mValue = (T) mValue.clone();

		if (getValue().equals(treeSrc.getValue())) {
			node.mValue = tree.getValue();

			for (TreeNode<T> n : tree.mChilds) {
				node.addChild((TreeNode<T>) n);
			}

			return node;
		}

		for (TreeNode<T> n : mChilds) {
			if (n.getValue().equals(treeSrc.getValue())) {
				node.addChild((TreeNode<T>) tree);
			} else {
				node.addChild((TreeNode<T>) n.merge(treeSrc, tree));
			}
		}

		return node;
	}

	@Override
	public boolean equals(Object obj) {

		TreeNode<T> node = (TreeNode<T>) obj;

		if (mChilds.size() != node.mChilds.size()) {
			return false;
		}

		for (int i = 0; i < mChilds.size(); i++) {
			TreeNode<T> child1 = mChilds.get(i);
			TreeNode<T> child2 = node.mChilds.get(i);

			if (!child1.equals(child2)) {
				return false;
			}
		}

		if (!mValue.equals(node.mValue)) {
			return false;
		}

		return true;
	}
}
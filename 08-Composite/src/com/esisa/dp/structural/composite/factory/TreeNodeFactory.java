package com.esisa.dp.structural.composite.factory;

import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.MutableTreeNode;

import com.esisa.dp.structural.composite.Composite;
import com.esisa.dp.structural.composite.Leaf;

// Utilisation de DefaultMutableTreeNode de Swing
public class TreeNodeFactory implements Factory{

	public TreeNodeFactory() {
		
	}

	@Override
	public Object createLeaf(Leaf leaf) {
		return new DefaultMutableTreeNode(leaf.getName());
	}

	@Override
	public Object createComposite(Composite composite) {
		DefaultMutableTreeNode node = new DefaultMutableTreeNode(composite.getName());
		int n = composite.size();
		// Chaque enfant est ajouté au noeud composite 
		for (int i = 0; i < n; i++) {
			node.add((MutableTreeNode) composite.get(i).construct());
		}
		return node;
	}
}

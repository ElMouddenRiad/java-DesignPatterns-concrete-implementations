package com.esisa.dp.structural.composite.factory;

import java.util.List;
import java.util.Vector;

import com.esisa.dp.structural.composite.Composite;
import com.esisa.dp.structural.composite.Leaf;

// Lister les fichiers correspondants à un type
public class FileListFactory implements Factory {
	private String type;
	
	public FileListFactory(String type) {
		this.type = type;
	}

	@Override
	public Object createLeaf(Leaf leaf) {
		List<String> list = new Vector<String>();
		if (leaf.getName().endsWith(type)) {
			list.add(leaf.getName());
		}
		return list;
	}

	@Override
	public Object createComposite(Composite composite) {
		List<String> list = new Vector<String>();
		int n = composite.size();
		for (int i = 0; i < n; i++) {
			list.addAll((List) composite.get(i).construct());
		}
		return list;
	}
}

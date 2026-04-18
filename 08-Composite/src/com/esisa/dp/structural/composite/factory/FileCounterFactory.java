package com.esisa.dp.structural.composite.factory;

import com.esisa.dp.structural.composite.Composite;
import com.esisa.dp.structural.composite.Leaf;

// Compter le nombre de fichiers ayant une extension (type) spécifique
public class FileCounterFactory implements Factory{
	private String type;
	
	public FileCounterFactory(String type) { // type = ".java
		this.type = type;
	}

	@Override
	public Object createLeaf(Leaf leaf) {
		return leaf.getName().endsWith(type) ? 1 : 0;
		// retourne 1 si leaf correspond au type recherché sinon 0
	}

	@Override
	public Object createComposite(Composite composite) {
		int counter = 0;
		int n = composite.size();
		// Parcourir tous les enfants et incrementer le compteur
		for (int i = 0; i < n; i++) {
			counter += (int)composite.get(i).construct();
		}
		return counter;
	}

}

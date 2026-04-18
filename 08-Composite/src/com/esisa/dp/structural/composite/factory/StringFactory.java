package com.esisa.dp.structural.composite.factory;

import com.esisa.dp.structural.composite.Composite;
import com.esisa.dp.structural.composite.Leaf;


// 1er exemple Création de la structure à base de chaines de caractères
public class StringFactory implements Factory {

	public StringFactory() {
		
	}

	@Override
	public Object createLeaf(Leaf leaf) {
		return leaf.getName();
	}

	@Override
	public Object createComposite(Composite composite) {
		StringBuffer s = new StringBuffer("<" + composite.getName() + "> (");
		int n = composite.size();
		for (int i = 0; i < n; i++) {
			s.append(composite.get(i).construct() + ",");
		}
		s.append(")");
		
		return s.toString();
	}

}

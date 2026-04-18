package com.esisa.dp.structural.composite.factory;

import com.esisa.dp.structural.composite.Composite;
import com.esisa.dp.structural.composite.Leaf;

// Abstract Factory
// Faire une représentation de notre arbre avec Leaf et Composite, 
// nous aurons besoin de deux fonctions de représentation
public interface Factory {
	// Création d'une représentation de la feuille
	public Object createLeaf(Leaf leaf);
	// Création d'une représentation du composite
	public Object createComposite(Composite composite);
}

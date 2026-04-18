package com.esisa.dp.structural.decorator;

import javax.swing.JComponent;

public abstract class Component {

	public Component() {
	}

	// C'est une opréation premettant de créer un composant Swing
	abstract public JComponent operation();
}

package com.esisa.dp.creational.factory.method;
import java.awt.event.ActionListener;

import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.JPanel;

abstract public class Creator extends JPanel {
	private static final long serialVersionUID = 1L;
	
	

	public Creator() {

	}

	public Creator(String... labels ) {
		for (String label : labels) {
			AbstractButton product = factoryMethod(label);
			add(product);
		}
	}

	public void add(String label ) {
		AbstractButton product = factoryMethod(label);
		add(product);
	}
	
	// Associer un Listener à tous les boutons de notre Jpanel
	public void addActionListener (ActionListener listener) {
		for (int i =0; i<getComponentCount(); i++) {
			AbstractButton product = (AbstractButton) getComponent(i);
			product.addActionListener(listener);
		}
	}
	
	public void group() {
		ButtonGroup g = new ButtonGroup();
		for (int i =0; i<getComponentCount(); i++) {
			AbstractButton product = (AbstractButton) getComponent(i);
			g.add(product);
		}
	}
	
	abstract public AbstractButton factoryMethod(String label);
	
}

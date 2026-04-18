package com.esisa.dp.structural.decorator;

import javax.swing.JComponent;

public class Decorator extends Component {
	private Component component; // Le composant à décorer
	
	public Decorator(Component component) {
		super();
		this.component = component;
	}

	@Override
	public JComponent operation() {
		// Pas de décor particulier
		return component.operation();
	}

}

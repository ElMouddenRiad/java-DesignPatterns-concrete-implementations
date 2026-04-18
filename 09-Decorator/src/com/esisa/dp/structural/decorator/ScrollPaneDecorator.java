package com.esisa.dp.structural.decorator;

import javax.swing.JComponent;
import javax.swing.JScrollPane;


// 1 er ConcreteDecorator utilisant JScrollPane et qui applique le comportement au Component principal
public class ScrollPaneDecorator extends Decorator{

	public ScrollPaneDecorator(Component component) {
		super(component);
	}

	@Override
	public JComponent operation() {
		JComponent view = super.operation();
		return addedBehavior(view);
	}
	
	public JComponent addedBehavior(JComponent view) {
		return new JScrollPane(view);
	}
}
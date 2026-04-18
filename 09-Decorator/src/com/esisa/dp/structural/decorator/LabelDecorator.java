package com.esisa.dp.structural.decorator;

import java.awt.FlowLayout;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;


// Deuxième ConcreteDecorator ajoutant un JLabel
public class LabelDecorator extends Decorator{
	private String label; // addedState
	
	public LabelDecorator(String label, Component component) {
		super(component);
		this.label = label.contains(":") ? label : label + ":";
	}
	
	@Override
	public JComponent operation() {
		JComponent view = super.operation();
		return addedBehavior(view);
	}
	
	public JComponent addedBehavior(JComponent view) {
		JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
		p.add(new JLabel(label));
		p.add(view);
		return p;
	}
}
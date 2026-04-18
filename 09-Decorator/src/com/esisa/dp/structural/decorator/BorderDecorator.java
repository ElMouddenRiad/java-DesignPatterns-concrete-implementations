package com.esisa.dp.structural.decorator;

import java.awt.Color;

import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;


// 3eme ConcreteDecorator utilisant Utilisant CompoundBorder avec une marge EmptyBorder interieure eet une LineBorder colorée
public class BorderDecorator extends Decorator {
	private Color color = Color.black;
	
	public BorderDecorator(Component component, Color color) {
		super(component);
		this.color = color;
	}
	
	@Override
	public JComponent operation() {
		JComponent view = super.operation();
		return addedBehavior(view);
	}
	
	public JComponent addedBehavior(JComponent view) {
		JPanel p = new JPanel();
		p.add(view);
		Border border = new CompoundBorder(
				new EmptyBorder(10, 10, 10, 10),
				new LineBorder(color)
				);
		p.setBorder(border);
		return p;
	}
}

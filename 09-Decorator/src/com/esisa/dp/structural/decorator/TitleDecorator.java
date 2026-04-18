package com.esisa.dp.structural.decorator;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;


// 4eme ConcreteDecorator utilisant TitleDecorator
// et ajoutant un titre avec des caractères spécifiques à un endroit (North, Center..) et en y ajoutant le component principal
public class TitleDecorator extends Decorator{
	private String title; // addedState
	private Color color = Color.gray; // addedState
	
	
	public TitleDecorator(Component component, String title) {
		super(component);
		this.title = title;
	}
	
	public TitleDecorator(Component component, String title, Color color) {
		super(component);
		this.title = title;
		this.color = color;
	}
	
	@Override
	public JComponent operation() {
		JComponent view = super.operation();
		return addedBehavior(view);
	}
	
	public JComponent addedBehavior(JComponent view) {
		JPanel p = new JPanel(new BorderLayout());
		JLabel label = new JLabel(title);
		p.add("North", label);
		p.add("Center", view);
		label.setOpaque(true);
		label.setBackground(color);
		label.setForeground(Color.white);
		label.setHorizontalAlignment(JLabel.CENTER);
		label.setFont(new Font("Segoe UI", Font.BOLD, 18));
		return p;
	}
}

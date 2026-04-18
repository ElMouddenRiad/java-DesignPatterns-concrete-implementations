package com.esisa.dp.structural.decorator;

import javax.swing.JComponent;
import javax.swing.JTextArea;

public class ConcreteComponent extends Component{
	private JComponent view;
	
	public ConcreteComponent() {
		view = new JTextArea(3, 50);
	}
	
	public ConcreteComponent(JComponent view) {
		super();
		this.view = view;
	}

	@Override
	public JComponent operation() {
		return view;
	}
}
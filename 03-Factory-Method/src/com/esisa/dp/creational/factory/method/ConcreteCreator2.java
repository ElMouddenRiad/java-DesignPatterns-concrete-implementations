package com.esisa.dp.creational.factory.method;

import javax.swing.AbstractButton;
import javax.swing.JRadioButton;

public class ConcreteCreator2 extends Creator{
	private static final long serialVersionUID = 1L;



	public ConcreteCreator2() {

	}
	
	

	public ConcreteCreator2(String... labels) {
		super(labels);
	}



	@Override
	public AbstractButton factoryMethod(String label) {
		return new JRadioButton(label);
	}

}

package com.esisa.dp.creational.factory.method;

import javax.swing.AbstractButton;
import javax.swing.JCheckBox;

public class ConcreteCreator1 extends Creator {
	private static final long serialVersionUID = 1L;

	public ConcreteCreator1() {

	}
	
	

	public ConcreteCreator1(String... labels) {
		super(labels);
	}



	@Override
	public AbstractButton factoryMethod(String label) {
		return new JCheckBox(label);
	}

}

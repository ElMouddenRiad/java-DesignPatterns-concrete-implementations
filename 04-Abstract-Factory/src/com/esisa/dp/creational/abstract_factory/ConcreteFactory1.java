package com.esisa.dp.creational.abstract_factory;

import java.util.Arrays;

import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JList;
import javax.swing.JTextField;
import javax.swing.text.JTextComponent;


/*
 * Une première famille d'objets : JTextField, JList, JComboBox
 */

public class ConcreteFactory1 implements AbstractFactory {

	public ConcreteFactory1() {
		
	}

	@Override
	public JTextComponent createProductA(int width) {
		return new JTextField(width);
	}

	@Override
	public JComponent createProductB(Object[][] data) {
		String rows[] = new String[data.length];
		for (int i = 0; i < rows.length; i++) {
			rows[i] = Arrays.toString(data[i]);
		}
		JList<String> list = new JList<String>(rows);
		return list;
	}

	@Override
	public JComponent createProductC(String... choices) {
		return new JComboBox<String>(choices);
	}

}

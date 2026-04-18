package com.esisa.dp.creational.abstract_factory;

import javax.swing.JComponent;
import javax.swing.text.JTextComponent;

public interface AbstractFactory {
	public JTextComponent createProductA(int width);
	public JComponent createProductB(Object data[][]);
	public JComponent createProductC(String...choices);
}

package com.esisa.dp.creational.factory.method;

import javax.swing.JFrame;

public class Client extends JFrame{
	private static final long serialVersionUID = 1L;
	
	private Creator creator;
	
	public Client() {
		//exp01();
		exp02();
		setContentPane(creator);
		pack();
		setResizable(false);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setVisible(true);
	}
	
	void exp01() {
		creator = new ConcreteCreator1("Creational", "Structural", "Behavioral");
	}
	
	void exp02() {
		creator = new ConcreteCreator2("Creational", "Structural", "Behavioral");
		creator.group();
	}
	public static void main(String[] args) {
		new Client();
	}
}

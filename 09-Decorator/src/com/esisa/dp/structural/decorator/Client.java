package com.esisa.dp.structural.decorator;

import java.awt.Color;

import javax.swing.JFrame;

public class Client extends JFrame {
	private static final long serialVersionUID = 1L;
	private Component component;
	
	public Client() {
		super("Le Design Pattern Decorator");
		init();
		exp01();
		exp02();
		exp04();
		exp03(Color.blue);
		exp03(Color.red);
		exp03(Color.black);
		exp03(Color.green);
		exp03(Color.pink);
		config();
	}
	
	void init() {
		component = new ConcreteComponent();
	}
	
	void config() {
		setContentPane(component.operation());
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		pack();
		setLocationRelativeTo(null);
		setVisible(true);
	}
	
	void exp01() {
		// L'ajout de la scroll barre comme nouveau comportement (addedBehaviour)
		// en appelant un decorateur
		component = new ScrollPaneDecorator(component);
	}
	
	void exp02() {
		component = new LabelDecorator("Intention du Decorator", component);
	}
	
	void exp03(Color color) {
		component = new BorderDecorator(component, color);
	}
	
	void exp04() {
		component = new TitleDecorator(component, "DesignPatterns");
	}
	
	public static void main(String[] args) {
		new Client();
	}

}
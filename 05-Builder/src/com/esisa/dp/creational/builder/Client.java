package com.esisa.dp.creational.builder;

import java.util.List;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class Client {
	private String source = "resources/design-patterns.txt";

	public Client() {
		application1();
		//application2();
	}
	
	void application1() {
		/*
		 * Construction d'une liste de Design Patterns recherchés par intention 
		 */
		Director director = new Director(new ConcreteBuilder1());
		List<DesignPattern > result =  (List<DesignPattern>) director.construct(source, "interface");
		for (DesignPattern pattern : result) {
			System.out.println(pattern.getName() + " : " + pattern.getIntent());
		}
	}
	
	void application2() {
		Builder builder = new ConcreteBuilder2("Id", "Name", "Category", "Intent");
		Director director = new Director(builder);
		JTable result = (JTable) director.construct(source, "Creational");
		JFrame f = new JFrame("Builder Design Pattern");
		f.setContentPane(new JScrollPane(result));
		f.setSize(500, 300);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setLocationRelativeTo(null);
		f.setVisible(true);
		
	}
	
	public static void main(String[] args) {
		new Client();
	}

}

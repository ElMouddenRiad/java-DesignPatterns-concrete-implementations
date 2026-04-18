package com.esisa.dp.creational.abstract_factory;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.text.JTextComponent;

public class Client extends JFrame {
	private static final long serialVersionUID = 1L;
	
	private AbstractFactory factory;
	private Object data[][] = {
			{1, "Singleton", "Creational"},
			{4, "Abstract Factory", "Creational"},
			{7, "Bridge", "Structural"},
			{8, "Composite", "Structural"},
			{13, "Chain of Responsability", "Behavioral"},
	};
	private String choices[] = {"Creational", "Structural", "Behavioral"};

	public Client(AbstractFactory factory) {
		this.factory = factory;
	}
	
	public void create() {
		JPanel p = new JPanel();
		p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
		
		
		JTextComponent a1 = factory.createProductA(50);
		JTextComponent a2 = factory.createProductA(50);
		JComponent b1 = factory.createProductB(data);
		JComponent c1 = factory.createProductC(choices);
		
		JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
		p1.add(new JLabel("Design Pattern : "));
		p1.add(new JScrollPane(a1));
		p.add(p1);
		
		JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
		p2.add(new JLabel("Intent : "));
		p2.add(new JScrollPane(a2));
		p.add(p2);
		
		JPanel p3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
		p3.add(new JLabel("Category : "));
		p3.add(c1);
		p.add(p3);
		
		JPanel p4 = new JPanel(new BorderLayout());
		p4.add("North", new JLabel("Catalogue : "));
		p4.add("Center", new JScrollPane(b1));
		p.add(p4);
		
		setContentPane(p);
		setSize(800, 500);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setVisible(true);
		
	}
	
	public static void main(String[] args) {
		//Client client = new Client(new ConcreteFactory1());
		Client client = new Client(new ConcreteFactory2("Id", "Name", "Category"));
		client.create();
	}

}

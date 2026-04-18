package com.esisa.dp.structural.decorator;

import java.awt.Color;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.LineNumberReader;
import java.io.Reader;

import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

public class KnownUses {

	public KnownUses() {
		//exp01();
		exp02();
	}
	
	void exp01() {
		try {
			// Component
			Reader cmponent = new FileReader(".."); // ConcreteComponent
			cmponent.read(); // operation()
			BufferedReader decorator1 = new BufferedReader(cmponent);
			decorator1.readLine(); // addedBehaviour
			LineNumberReader decorator2 = new LineNumberReader(decorator1);
			decorator2.getLineNumber();
			decorator2.lines();
			decorator2.close();
			
		} catch (Exception e) {
			System.out.println("Error" + e.getMessage());
		}
	}
	
	void exp02() {
		Border border = new LineBorder(Color.black); //ConcreteComponent
		border = new TitledBorder(border, "title"); // addedState : title, EmptyBorder 
		// ConcreteDecorator = TitleBorder et CompoundBorder
		border = new CompoundBorder(
				new EmptyBorder(10, 10, 10, 10),
				new CompoundBorder(
						border,
						new EmptyBorder(10, 10, 10, 10))
				);
	}
	
	public static void main(String[] args) {
		new KnownUses();
	}
}

package com.esisa.dp.creational.builder.application;

import java.awt.Color;

import javax.swing.JFrame;

/*
 * Dans cet exercice, nous disposons d'un fichier de spécification de la structure d'un damier
 * (CheckerBoard), qui se présente comme suit :
 * 
 * ---- damier.txt ----
 * 8, 8
 * 1, 5, black
 * 2, 6, red
 * 5, 2, yellow
 * 7, 7, green
 * 8, 5, cyan
 * ---------------------
 * 
 * L'objectif de l'exercice est de construire 2 représentations différentes du damier à base 
 * du meme processus de construction : 
 * 1- La première représentation est une représentation mémoire nommée :
 * Checkerboard
 * 2- La deuxième représentation est représentation graphique à base d'une JTable dans un JPanel :
 * CheckerboardPanel
 * 
 * On réalisera le travail à base du Design Pattern Builder
 * Les étapes à prévoir sont init(row...), cell(row...) et construct()
 * On aura besoin des classes suivantes :
 * + Checkerboard
 * + CheckerboardPanel
 * + Director
 * + Builder<interface>
 * + CheckerboardBuilder
 * + CheckerboardFrameBuilder
 * + Colour <enum>
 * 
 */
public class Client {
	private Director director;

	public Client() {
		//exp01();
		director = new Director();
		application1();
		application2();
	}
	
	void exp01() {
		System.out.println(Colour.black);
		System.out.println(Colour.black.getClass().getName());
		System.out.println(Colour.green.ordinal());
		System.out.println(Colour.green.name());
		System.out.println(Colour.valueOf("red"));
		Colour c1 = Colour.valueOf("red");
		System.out.println(c1 == Colour.red);
		// Colour.black = Colour.red  FAUX
		
		System.out.println(Colour.red.getValue());
		String colorString = "pink";
		Color color = Colour.valueOf(colorString).getValue();
		System.out.println(color);
	}
	
	void application1() {
		director.setBuilder(new CheckerboardBuilder());
		Checkerboard result = (Checkerboard) director.build("resources/damier.txt");
		System.out.println(result);
	}
	
	void application2() {
		director.setBuilder(new CheckerboardFrameBuilder());
		JFrame result = (JFrame) director.build("resources/damier.txt");
		result.setVisible(true);
	}

	public static void main(String[] args) {
		new Client();
	}
}

package com.esisa.dp.structural.flyweight;

import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;

// Dans notre cas est également la classe ConcreteFlyweight et au lieu d'une interface elle est explécitement implementée
public class Flyweight {
	private static String path = "resources/";
	private static String type = ".png";
	private String name; // Etat intrinsèque (partagé)
	private Image image; // Etat intrinsèque (partagé)
	
	// chaque instance est un concreteFlyweight
	public Flyweight(String name) {
		this.name = name;
		loadImage();
	}
	
	//1
	public void loadImage() {
		ImageIcon icon = new ImageIcon(path + name + type);
		image = icon.getImage();
	}
	
	public String getName() {
		return name;
	}
	
	public void paint(int x, int y, Graphics g ) { // Extrinsic States
		g.drawImage(image, x, y, null);
	}
}

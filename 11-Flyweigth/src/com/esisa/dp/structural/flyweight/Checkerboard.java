package com.esisa.dp.structural.flyweight;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.List;
import java.util.Vector;

import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;

//6 : Définir le checkerboard qui utilisera les objets Flyweight
public class Checkerboard extends JPanel {
	private static final long serialVersionUID = 1L;
	
	private int size, rows, cols;
	
	// 10
	private List<Flyweight> flyweights;

	public Checkerboard(int size, int rows, int cols) {
		this.size = size;
		this.rows = rows;
		this.cols = cols;
		setBorder(new EtchedBorder());
		setBackground(Color.white);
		
		//11 : initialiser la liste des flyweights
		flyweights = new Vector<Flyweight>();
	}
	
	//12
	public void add(Flyweight flyweight) {
		flyweights.add(flyweight);
		// mettre à jour l'affichage
		repaint();
	}

	//8 : Dessiner le damier et les objets flyweight
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		int height = getHeight();
		int width = getWidth();
		
		// Déssiner les cellules du damier
		for (int i = 0; i <= cols; i++) {
			g.drawLine(i * size, 0, i * size, height);
		}
		for (int i = 0; i <= rows; i++) {
			g.drawLine(0, i * size , width, i * size);
		}
		
		//14 : Dessin des Images des flyweights
		int n = flyweights.size();
		for (int i = 0; i < n; i++) {
			int col = i % cols;;
			int row = i / cols;
			int x = col * size;
			int y = row * size;
			flyweights.get(i).paint(x, y, g);
		}
	}
	
	//7 : La taille du damier
	@Override
	public Dimension getPreferredSize() {
		return new Dimension(cols * size, rows * size);
	}
}

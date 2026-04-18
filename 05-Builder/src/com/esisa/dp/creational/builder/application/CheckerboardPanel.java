package com.esisa.dp.creational.builder.application;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JPanel;


// Produit du ConcreteBuilder CheckerboardFrameBuilder
public class CheckerboardPanel extends JPanel{
	private static final long serialVersionUID = 1L;
	private Color data[][];
	private int width, height;

	public CheckerboardPanel(int width, int height, int rows, int cols) {
		this.width = width;
		this.height = height;
		
		data =new Color[rows][cols];
		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data.length; j++) {
				data[i][j] = Color.white;
			}
		}
	}
	
	public void setCell(int row, int col, Color color) {
		data[row][col] = color;
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		int w = width / data[0].length;
		int h = height / data.length;
		
		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				g.setColor(Color.black);
				g.drawRect(j * h, i * w, w, h);
				
				g.setColor(data[i][j]);
				g.fillRect(j * h + 1, i * w + 1, w - 2, h - 2);
			}
		}
	}
	
	@Override
	public Dimension getPreferredSize() {
		return new Dimension(width,height);
	}

}

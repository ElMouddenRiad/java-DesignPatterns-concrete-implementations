package com.esisa.dp.structural.adapter.sample;

import java.awt.Dimension;
import java.awt.Graphics;
import java.util.List;
import java.util.Vector;

import javax.swing.JPanel;

// Client
public class Screen extends JPanel{
	private static final long serialVersionUID = 1L;
	
	private int width, height;
	private List<Shape> shapes;

	public Screen(int width, int height) {
		this.width = width;
		this.height = height;
		shapes = new Vector<Shape>();
	}
	
	@Override
	public Dimension getPreferredSize() {
		return new Dimension(width, height);
	}
	
	public void add(Shape shape) {
		shapes.add(shape);
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		for (Shape shape : shapes) {
			shape.paint(g);
		}
	}

}

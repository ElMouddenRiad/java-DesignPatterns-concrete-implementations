package com.esisa.dp.structural.adapter.sample;

import java.awt.Graphics;

// Adaptee pour Line
public class Line {
	private int x1,y1, x2, y2;
	
	public Line(int x1, int y1, int x2, int y2) {
		super();
		this.x1 = x1;
		this.y1 = y1;
		this.x2 = x2;
		this.y2 = y2;
	}
	
	public void dessiner(Graphics g) {
		g.drawLine(x1, y1, x2, y2);
	}

}

package com.esisa.dp.structural.adapter.sample;

import java.awt.Graphics;

public class LineAdapter extends Line implements Shape{


	public LineAdapter(int x1, int y1, int x2, int y2) {
		super(x1, y1, x2, y2);
	}

	@Override
	public void paint(Graphics g) {
		dessiner(g);
	}

}

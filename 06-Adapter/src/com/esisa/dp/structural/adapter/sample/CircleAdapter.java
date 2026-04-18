package com.esisa.dp.structural.adapter.sample;

import java.awt.Graphics;

public class CircleAdapter extends Circle implements Shape{



	public CircleAdapter(int x, int y, int ray) {
		super(x, y, ray);
	}

	@Override
	public void paint(Graphics g) {
		draw(g);
	}

}

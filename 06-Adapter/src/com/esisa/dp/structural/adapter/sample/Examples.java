package com.esisa.dp.structural.adapter.sample;

import javax.swing.JFrame;

public class Examples extends JFrame {
	private static final long serialVersionUID = 1L;
	
	private Screen screen;

	public Examples() {
		screen = new Screen(800, 500);
		init();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setContentPane(screen);
		pack();
		setLocationRelativeTo(null);
		setVisible(true);
	}
	
	void init() {
		screen.add(new CircleAdapter(100, 200, 80));
		screen.add(new CircleAdapter(400, 300, 100));
		screen.add(new CircleAdapter(200, 400, 50));
		
		screen.add(new RectangleAdapter(200, 100, 80, 50));
		screen.add(new RectangleAdapter(500, 200, 150, 80));
		
		screen.add(new LineAdapter(500, 100, 750, 300));
		screen.add(new LineAdapter(200, 300, 500, 400));
	}
	
	public static void main(String[] args) {
		new Examples();
	}

}

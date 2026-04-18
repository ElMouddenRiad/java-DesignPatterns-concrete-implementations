package com.esisa.dp.structural.flyweight;

import javax.swing.JFrame;

public class FlyweightGenerator extends JFrame {
	private static final long serialVersionUID = 1L;

	private Checkerboard checkerboard;
	private String icons[] = {"Ampeross", "Blackvariant", "Guillendesign","NoMachine" ,"Papirus1", "Subsurface",
			"Logos"};
	private FlyweightFactory flyweightFactory;
	
	public FlyweightGenerator(Checkerboard checkerboard) {
		flyweightFactory = new FlyweightFactory();
		this.checkerboard = checkerboard;
	}
	
	
	private void run() {
		for (int i = 0; i < 100; i++) {
			String key = icons[(int) (Math.random() * icons.length)];
			Flyweight flyweight = flyweightFactory.getFlyweight(key);
			
			//13
			checkerboard.add(flyweight);
			
			//15
			try {
				Thread.sleep(100);
				System.out.println(">> Requests : " + flyweightFactory.getRequests()
				+ ", Created : " + flyweightFactory.size()
				);
				
			} catch (Exception e) {
				System.out.println("Erreur" + e.getMessage());
			}
		}
	}
	
	public static void main(String[] args) {
		Checkerboard checkerboard = new Checkerboard(64, 10, 10);
		FlyweightGenerator generator = new FlyweightGenerator(checkerboard);
		generator.run();
	}
}

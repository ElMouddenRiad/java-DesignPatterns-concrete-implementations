package com.esisa.dp.creational.builder.application;

import java.awt.Color;

public enum Colour {
	black(Color.black), 
	white, 
	red(Color.red), 
	green(Color.green), 
	cyan(Color.cyan), 
	yellow(Color.yellow), 
	pink(Color.pink),
	blue(Color.blue);
	
	private Color value = Color.white;
	
	

	private Colour(Color value) {
		this.value = value;
	}

	private Colour() {

	}
	
	public Color getValue() {
		return value;
	}

	public void setValue(Color value) {
		this.value = value;
	}
	
	
}

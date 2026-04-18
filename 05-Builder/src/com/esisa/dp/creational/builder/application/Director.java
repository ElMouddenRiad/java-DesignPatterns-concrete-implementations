package com.esisa.dp.creational.builder.application;

import java.awt.Color;
import java.io.BufferedReader;
import java.io.FileReader;

public class Director {
	private Builder builder;
	
	public Director() {
		
	}

	public Director(Builder builder) {
		super();
		this.builder = builder;
	}

	public void setBuilder(Builder builder) {
		this.builder = builder;
	}
	
	public Object build(String source) {
		try {
			BufferedReader in = new BufferedReader(new FileReader(source));
			String s = in.readLine();
			String t[] = s.split(",");
			int rows = Integer.parseInt(t[0].trim());
			int cols = Integer.parseInt(t[1].trim());
			builder.init(rows, cols);
			
			s = in.readLine();
			while(s != null) {
				t = s.split(",");
				int row = Integer.parseInt(t[0].trim());
				int col = Integer.parseInt(t[1].trim());
				Color color = Colour.valueOf(t[2].trim()).getValue();
				builder.cell(row, col, color);
				
				s = in.readLine();
				
			}
			in.close();
			builder.construct();
			return builder.getResult();
		}
		catch (Exception e) {
			System.out.println("Erreur : " + e.getMessage());
			return null;
		}
	}
}

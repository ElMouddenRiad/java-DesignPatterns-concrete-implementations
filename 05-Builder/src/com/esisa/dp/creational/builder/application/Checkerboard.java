package com.esisa.dp.creational.builder.application;

import java.awt.Color;
import java.util.Arrays;
import java.util.Iterator;


// Un produit du builder CheckerboardBuilder
public class Checkerboard {
	private Color data[][];
	
	public Checkerboard(int rows, int cols) {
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
	
	public Color getColor(int row, int col) {
		return data[row][col];
	}

	public Color[][] getData() {
		return data;
	}

	@Override
	public String toString() {
		StringBuffer s = new StringBuffer("");
		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data.length; j++) {
				s.append("[" + data[i][j].getRed() + ", " 
						+ data[i][j].getGreen() + ", " + data[i][j].getBlue() + "] ");
			}
			s.append("\n");
		}
		return s.toString();
	}
	
	
}

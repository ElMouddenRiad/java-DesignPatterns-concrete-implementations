package com.esisa.dp.creational.builder.application;

import java.awt.Color;


// 1 er ConcreteBuilder pour le produit Checkerboard
public class CheckerboardBuilder implements Builder {
	private Checkerboard result;
	
	public CheckerboardBuilder() {
	}
	
	public Checkerboard getResult() {
		return result;
	}

	@Override
	public void init(int rows, int cols) {
		result = new Checkerboard(rows, cols);
	}

	@Override
	public void cell(int row, int col, Color color) {
		result.setCell(row - 1, col - 1, color);
	}

	@Override
	public void construct() {
		
	}
}

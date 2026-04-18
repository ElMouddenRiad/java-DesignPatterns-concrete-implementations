package com.esisa.dp.creational.builder.application;

import java.awt.Color;

public interface Builder {
	public void init(int rows, int cols);
	public void cell(int row, int col, Color color);
	public void construct();
	
	public Object getResult();
}

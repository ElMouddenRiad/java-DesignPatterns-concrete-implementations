package com.esisa.dp.creational.builder.application;

import java.awt.Color;

import javax.swing.JFrame;


// Un 2 ème ConcreteBuilder pour le produit CheckerboardPanel
public class CheckerboardFrameBuilder implements Builder{
	private JFrame result;
	private CheckerboardPanel panel;
	

	public CheckerboardFrameBuilder() {
		
	}
	
	public JFrame getResult() {
		return result;
	}

	@Override
	public void init(int rows, int cols) {
		panel = new CheckerboardPanel(500, 500, rows, cols);
	}

	@Override
	public void cell(int row, int col, Color color) {
		panel.setCell(row - 1, col - 1, color);
		
	}

	@Override
	public void construct() {
		result = new JFrame();
		result.setContentPane(panel);
		result.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		result.pack();
		result.setResizable(true);
		result.setLocationRelativeTo(null);
	}

}

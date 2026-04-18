package com.esisa.dp.creational.builder;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/*
 * On cible par ce builder la création d'une JTable
 */
public class ConcreteBuilder2 implements Builder{
	private JTable result;
	private DefaultTableModel model;
	private String titles[];
	private String row[];
	
	public ConcreteBuilder2(String...tiltes) {
		this.titles=tiltes;
	}

	public JTable getResult() {
		return result;
	}

	@Override
	public void init() {
		model = new DefaultTableModel(titles,0);
		result = new JTable(model);
	}

	@Override
	public void setRow(String... row) {
		this.row = row;
	}

	/*
	 * Filtrage par catégorie
	 */
	@Override
	public void filter(String keyword) {
		if (row[2].toLowerCase().contains(keyword.toLowerCase())) {
			model.addRow(row);
		}
	}

	@Override
	public void construct() {
		
	}

	
}

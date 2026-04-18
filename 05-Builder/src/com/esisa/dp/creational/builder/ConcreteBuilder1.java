package com.esisa.dp.creational.builder;

import java.util.List;
import java.util.Vector;

/*
 * Construire une liste triée de Design Patterns avec une recherche par mot clé dans l'intent
 */
public class ConcreteBuilder1 implements Builder {
	private List<DesignPattern> result;
	private DesignPattern pattern;
	
	public ConcreteBuilder1() {
	}

	public List<DesignPattern> getResult() {
		return result;
	}

	public void init() {
		result = new Vector<DesignPattern>();	
	}

	public void setRow(String... row) {
		int id = 0;
		try {
			id = Integer.parseInt(row[0]);
		} catch (Exception e) {
			
		}
		pattern = new DesignPattern(id,row[1],row[2],row[3]);
	}

	public void filter(String keyword) {
		if (pattern.getIntent().toLowerCase().contains(keyword.toLowerCase())) {
			result.add(pattern);
		}
	}

	
	public void construct() {
		for (int i = 0; i < result.size(); i++) {
			int min = i;
			for (int j = i+1; j < result.size(); j++) {
				if (result.get(j).getName().compareTo(result.get(min).getName()) < 0 ) {
					min = j;
				}
			}
			DesignPattern tmp = result.get(i);
			result.set(i,  result.get(min));
			result.set(min, tmp);
		}
	}
}

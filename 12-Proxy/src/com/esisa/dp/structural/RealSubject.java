package com.esisa.dp.structural;

import java.util.LinkedList;
import java.util.List;

//2 : La classe implémentant réellement les méthodes de la logique métier qui seront utilisées par les Clients
public class RealSubject implements Subject {
	// la classe va gérer une lsite de chaines de caractères
	private LinkedList<String> data;
	
	public RealSubject() {
		data = new LinkedList<String>();
	}

	@Override
	public void insert(String item) {
		data.add(item);
	}

	@Override
	public void update(int index, String item) {
		data.set(index, item);
	}

	@Override
	public String delete(int index) {
		return data.remove(index);
	}

	@Override
	public String select(int index) {
		return data.get(index);
	}

	@Override
	public List<String> selectAll() {
		return data;
	}

	@Override
	public int size() {
		return data.size();
	}

}

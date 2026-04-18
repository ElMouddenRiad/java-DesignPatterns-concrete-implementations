package com.esisa.dp.structural.decorator;

import java.util.Arrays;
import java.util.List;

import com.esisa.dp.structural.Subject;

// 7 : 2eme proxy : de journalisation
public class LoggingProxy implements Subject{
	private Subject subject;
	
	public LoggingProxy(Subject subject) {
		super();
		this.subject = subject;
	}

	// Ajouter la fonctionnalité de journalisation log sur toutes les méthodes
	public void insert(String item) {
		subject.insert(item);
		log("insert", item);
	}

	public void update(int index, String item) {
		subject.update(index, item);
		log("update", index, item);
	}

	public String delete(int index) {
		String item = subject.delete(index);
		log("delete", index, item);
		return item;
	}

	public String select(int index) {
		String item = subject.select(index);
		log("select", index, item);
		return item;
	}

	public List<String> selectAll() {
		List<String> data = subject.selectAll();
		log("selectAll", data.size());
		return data;
	}

	public int size() {
		int s = subject.size();
		log("size", s);
		return s;
	}
	
	private void log(String action, Object ...data) {
		System.out.println(">> ACTION '" + action + "'" + ", by'"
				+ Thread.currentThread().getName() + "', on "
				+ Arrays.toString(data));
	}

}

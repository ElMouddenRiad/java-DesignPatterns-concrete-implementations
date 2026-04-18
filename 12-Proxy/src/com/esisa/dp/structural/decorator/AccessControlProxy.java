package com.esisa.dp.structural.decorator;

import java.util.Hashtable;
import java.util.List;
import java.util.Vector;

import com.esisa.dp.structural.Subject;

// 8 : 3eme proxy pour les permissions sur les actions
public class AccessControlProxy implements Subject{
	private Subject subject;
	private Hashtable<String, String> grants;

	public AccessControlProxy(Subject subject) {
		super();
		this.subject = subject;
		grants = new Hashtable<String, String>();
		// Definir les permissions pour chaque client
		grants.put("User", "select,selectAll,size");
		grants.put("Admin", "select,selectAll,size,insert,update,delete");
		grants.put("Manager", "select,selectAll,size,insert");
		grants.put("main", "select,selectAll,size");
	}

	public void insert(String item) {
		if (check("insert")) {
			subject.insert(item);
		}
	}

	public void update(int index, String item) {
		if (check("update")) {
			subject.update(index, item);
		}
	}

	public String delete(int index) {
		if (check("delete")) {
			return subject.delete(index);
		}
		else {
			return null;
		}
	}

	public String select(int index) {
		if (check("select")) {
			return subject.select(index);
		}
		else {
			return null;
		}
	}

	public List<String> selectAll() {
		if (check("selectAll")) {
			return subject.selectAll();
		}
		return new Vector<String>();
	}

	public int size() {
		if (check("size")) {
			return subject.size();
		}
		else {
			return 0;
		}
	}
	
	private boolean check(String action) {
		String name = Thread.currentThread().getName();
		String actions = grants.get(name);
		if (actions.contains(action)) {
			return true;
		}
		else {
			error("Client with role [" + name + "]  is not allowed to perform " + "'" + action + "' Action.");
			return false;
		}
	}
	
	private void error(String message) {
		System.out.println("### ACCESS CONTROL ERROR : " + message);
	}
	

}

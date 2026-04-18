package com.esisa.dp.structural;

import java.util.List;

//6 : 1 er Proxy qui agit comme intermédiaire entre le client et le RealSubject
public class SynchronizationProxy implements Subject {
	private RealSubject subject;
	
	public SynchronizationProxy(RealSubject subject) {
		super();
		this.subject = subject;
	}

	// Ajoute des fonctionnalités supplémentaires aux méthodes de RealSubject, avec safe-thread
	synchronized public void insert(String item) {
		subject.insert(item);
	}

	synchronized public void update(int index, String item) {
		subject.update(index, item);
	}

	synchronized public String delete(int index) {
		return subject.delete(index);
	}

	synchronized public String select(int index) {
		return subject.select(index);
	}

	synchronized public List<String> selectAll() {
		return subject.selectAll();
	}

	synchronized public int size() {
		return subject.size();
	}

	
}

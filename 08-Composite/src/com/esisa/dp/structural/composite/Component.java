package com.esisa.dp.structural.composite;

import com.esisa.dp.structural.composite.factory.Factory;

abstract public class Component {
	private String name;
	// Pour faire sortir l'opération : Combination avec Abstract Factory
	protected Factory factory;
	
	public Component() {
		
	}

	public Component(String name) {
		super();
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void add(Component component) {
		
	}
	
	public Component remove(int index) {
		return null;
	}
	
	public Component get(int index) {
		return null;	
	}
	
	public int size() {
		return 0;
	}
	
	abstract public void operation();
	abstract public Object construct(); 
	public void setFactory(Factory factory) {
		this.factory = factory;
	}
}

package com.esisa.dp.structural.bridge;

public class Abstraction {
	private Implementor implementor = null;

	public Abstraction() {
	}
	
	public void setImplementor(Implementor implementor) {
		this.implementor = implementor;
	}
	
	public void add() {
		log("Ajout d'un nouvel élément");
	}
	
	public void remove() {
		log("Suppression élément");
	}
	
	public void search() {
		log("Recherche de données");
	}
	
	// operation
	public void log(String message) {
		if (implementor != null ) implementor.log(message);
	}
}

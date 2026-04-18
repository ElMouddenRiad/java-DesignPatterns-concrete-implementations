package com.esisa.dp.structural.adapter;

public class Client {

	public Client() {
	}

	public void handlesolution1(Object targets[]) { // Solution Classique
		// Objectif de la manipulation : l'affichage des objets
		// à l'aide de leur méthode d'affichage
		for (Object target : targets) {
			if (target instanceof Adaptee1) {
				((Adaptee1)target).print();
			}
			else if (target instanceof Adaptee2) {
				((Adaptee2)target).log();
			}
			else if (target instanceof Adaptee3) {
				((Adaptee3)target).write();
			}
		}
	}
	
	public void handle(Target targets[]) { // Solution basée sur le Design Pattern Adapter
		// Objectif de la manipulation : l'affichage des objets
		// à l'aide de leur méthode d'affichage
		for (Target target : targets) {
			target.log();
		}
	}
}

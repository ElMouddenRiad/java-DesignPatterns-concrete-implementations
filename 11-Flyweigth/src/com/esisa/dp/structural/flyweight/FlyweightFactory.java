package com.esisa.dp.structural.flyweight;

import java.util.Hashtable;

// 2 : Classe se charge de creer une seule instance des objets et les stocker dans une hashtable
public class FlyweightFactory {
	private int requests;
	private Hashtable<String, Flyweight> flyweights;
	
	public FlyweightFactory() {
		flyweights = new Hashtable<String, Flyweight>();
	}

	//3 : récupère un objet Flyweight
	public Flyweight getFlyweight(String key) {
		
		//4
		requests++;
		
		Flyweight flyweight = flyweights.get(key);
		if (flyweight == null) {
			// Si le flyweight n'existe pas dans la table on le creer et on l'ajoute
			flyweight = new Flyweight(key);
			flyweights.put(key, flyweight);
		}
		return flyweight;
	}
	
	public int getRequests() { // Nombre de fois qu'on a eu besoin d'un flyweight
		return requests;
	}
	
	public int size() {
		return flyweights.size(); // Nombre de flyweights crées
	}
	
}

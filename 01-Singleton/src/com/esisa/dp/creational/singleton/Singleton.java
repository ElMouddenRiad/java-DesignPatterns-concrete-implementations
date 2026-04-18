package com.esisa.dp.creational.singleton;

// Est une classe qu'on ne peut instancier qu'une et une seule fois
// Cela est possible avec 2 solutions : classe abstract, ou bien private constructor
public class Singleton {
	private int id = 1;
	private String name = "singleton";
	// avec la 2ème solution , nous avons une instance unique du singleton :
	// private static Singleton instance = new Singleton();
	// Ou une alternative (GOF) : Lazy Instanciation
	private static Singleton instance = null;
	
	private Singleton() {

	}
	
	private Singleton(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}


	// la méthode de récupération doit etre aussi une méthode de classe et non pas d'objet
	// donc doit etre statique
	public static Singleton getInstance() {
		//Lazy Instanciation
		if (instance == null) {
			instance = new Singleton();
		}
		return instance;
	}

	public static Singleton getInstance(int id, String name) {
		//Lazy Instanciation
		if (instance == null) {
			instance = new Singleton(id, name);
		}
		return instance;
	}

	@Override
	public String toString() {
		return "Singleton [id=" + id + ", name=" + name + "]";
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
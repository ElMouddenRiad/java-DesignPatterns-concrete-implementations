package com.esisa.dp.behavioral.chain_of_responsability;

// 1 : classe abstraite suite à la méthode handleRequest() qui doit etre implementée par les concreteHandlers
public abstract class Handler {
	private String name;
	private Handler succesor;
	
	public Handler() {
		this.name = getClass().getSimpleName();
	}

	// 2 ; à chaque successeur on ajoute à la queue de la liste qui revient à ajouter à la sous-chaine
	public void add(Handler handler) {
		if (succesor == null) succesor = handler;
		else succesor.add(handler);
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	// 8 : Remettre la logique de la condition de handleRequest dans une fonction next, passer la request au successor
	public Response next(Request request) {
		if (succesor != null) return succesor.handleRequest(request);
		else return new Response(); 
	}
	
	abstract public Response handleRequest(Request request);
}

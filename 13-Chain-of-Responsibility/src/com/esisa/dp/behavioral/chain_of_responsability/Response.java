package com.esisa.dp.behavioral.chain_of_responsability;

import java.util.Hashtable;
import java.util.List;
import java.util.Vector;

// 6 :
public class Response {
	private String status = "success";
	private List<Error> errors;
	private Hashtable<String, Object> models;
	
	public Response() {
		errors = new Vector<Error>();
		models = new Hashtable<String, Object>();
	}

	// Ajouter une erreur
	public void addError(Error error) {
		errors.add(error);
		status = "Erreur";
	}
	
	// Ajouter une valeur validée au modèle
	public void addModel(String name, Object value) {
		models.put(name, value);
	}
	
	public List<Error> getErrors() {
		return errors;
	}
	
	public Hashtable<String, Object> getModels() {
		return models;
	}
	
	public String getStatus() {
		return status;
	}
}

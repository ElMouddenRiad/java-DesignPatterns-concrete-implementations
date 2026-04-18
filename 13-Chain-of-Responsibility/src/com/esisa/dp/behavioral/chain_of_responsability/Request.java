package com.esisa.dp.behavioral.chain_of_responsability;

import java.util.Hashtable;

// 3 : Encapsuler les données sous forme de paires clé = valeur et séparées par &
public class Request {
	private Hashtable<String, String> parameters;
	
	public Request(String value) { // Paramètre HTTP : p1=v1&p2=v2&...
		parameters = new Hashtable<String, String>();
		
		String params[] = value.split("&");
		for (String param : params) {
			String t[] = param.split("=");
			parameters.put(t[0], t[1]);
		}
	}

	
	// Récuperer la valeur d'un parametre spécifique
	public String getParameter(String param) {
		return parameters.get(param);
	}
	
	// Récuperer les parametres
	public Hashtable<String, String> getParameters() {
		return parameters;
	}
	
	public String[] getParameterNames() {
		return parameters.keySet().toArray(new String[0]);
	}
}

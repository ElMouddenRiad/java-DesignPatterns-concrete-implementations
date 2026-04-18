package com.esisa.dp.behavioral.chain_of_responsability;

import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;
import java.util.Set;

import com.esisa.dp.behavioral.chain_of_responsability.handlers.DateConverter;
import com.esisa.dp.behavioral.chain_of_responsability.handlers.DoubleRangeValidator;
import com.esisa.dp.behavioral.chain_of_responsability.handlers.IntegerValidator;
import com.esisa.dp.behavioral.chain_of_responsability.handlers.StringLengthValidator;

// 4 : 
public class Client {
	private String httpParameters = "id=101&title=Design Patterns in Java&price=850.23&date=02/01/2025";
	private Request request;
	
	// 11 : Ajout de la chaine de résponsabilité pour y ajouter les differents cocnreteHandlers
	private Handler chainOfResponsability;
	
	public Client() {
		init();
		//exp01();
		exp02();
	}
	
	void init() {
		request = new Request(httpParameters);
		// Initialiser la chaine de résponsabilité avec les differents ConcreteHandlers 
		chainOfResponsability = new IntegerValidator("id", 10, 101); // l'id doit etre un entier entre 10 et 101
		chainOfResponsability.add(new StringLengthValidator("title", 0, 30)); // le titre doit etre compris entre 0 et 30 car
		chainOfResponsability.add(new DoubleRangeValidator("price", 0 , 1000)); // le prix doit etre compris entre 0 et 1000
		chainOfResponsability.add(new DateConverter("date")); // Convertir la Date de chaine de cacatères en un Objet Date
	}
	
	void exp01() {
		System.out.println("title : " + request.getParameter("title"));
		String params[] = request.getParameterNames();
		System.out.println("params : " + Arrays.toString(params));
	}
	
	void exp02() {
		Response response = chainOfResponsability.handleRequest(request);
		System.out.println("+ status : " + response.getStatus());
		List<Error> errors = response.getErrors();
		System.out.println("+ Nombre d'erreurs : " + errors.size());
		for (Error error : errors) {
			System.out.println("\t" + error);
		}
		Hashtable<String, Object> models = response.getModels();
		System.out.println("+ Modèles de données : " + models.size());
		Set<String> params = models.keySet();
		for (String param : params) {
			System.out.println("\t - " + param + " : " + models.get(param));
		}
	}

	public static void main(String[] args) {
		new Client();
	}
}

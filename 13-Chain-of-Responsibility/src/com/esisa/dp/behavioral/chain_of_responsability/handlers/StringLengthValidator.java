package com.esisa.dp.behavioral.chain_of_responsability.handlers;

import com.esisa.dp.behavioral.chain_of_responsability.Error;
import com.esisa.dp.behavioral.chain_of_responsability.Handler;
import com.esisa.dp.behavioral.chain_of_responsability.Request;
import com.esisa.dp.behavioral.chain_of_responsability.Response;

// 12 : 2eme ConcreteHandler pour veifier si le titre de type String est valide
public class StringLengthValidator extends Handler{
	private String param;
	private int min,max;
	public StringLengthValidator(String param, int min, int max) {
		super();
		this.param = param;
		this.min = min;
		this.max = max;
	}
	@Override
	public Response handleRequest(Request request) {
		//récupération de la valeur du aprametre
		String value = request.getParameter(param);
		// passer au prochain handler
		Response response = next(request);
		// Verifciaiton de la présence du parametre
		if(value == null) {
			response.addError(new Error(this, param, "Not Found"));
			return response;
		}
		
		// Gérer la validité de la valuer avec une range de longuer de chaine de caractères
		if (value.length() < min || value.length() > max) {
			response.addError(new Error(this, param, "Not in range [" + min + " - " + max + "]"));
		}
		response.addModel(param, value);
		return response;
	}

}

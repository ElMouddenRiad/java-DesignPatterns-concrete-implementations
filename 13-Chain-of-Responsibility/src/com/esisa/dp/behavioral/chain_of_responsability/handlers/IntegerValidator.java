package com.esisa.dp.behavioral.chain_of_responsability.handlers;

import com.esisa.dp.behavioral.chain_of_responsability.Error;
import com.esisa.dp.behavioral.chain_of_responsability.Handler;
import com.esisa.dp.behavioral.chain_of_responsability.Request;
import com.esisa.dp.behavioral.chain_of_responsability.Response;

// 5 : 2eme Concrete Handler : Verifier si l'id est un integer valide
public class IntegerValidator extends Handler {
	private String param;
	private int min, max;

	public IntegerValidator(String param, int min, int max) {
		super();
		this.param = param;
		this.min = min;
		this.max = max;
	}

	@Override
	public Response handleRequest(Request request) {
		String value = request.getParameter(param);
		
		// 9 : l'utilisation de next
		Response response = next(request); // Passe la requête au handler suivant
		if(value == null) {
			response.addError(new Error(this, param, "Not Found"));
			return response;
		}
		
		try { // Si l'Id appartient à la plage Spécifié il est ajouté au Modèle
			int v = Integer.parseInt(value);
			if (v >= min && v <= max) {

				// 10 :
				response.addModel(param, v);
				return response;
			}
			else { // Sinon Erreur ajoutée à la réponse
				response.addError(new Error(this, param, "Not in range [" + min + " - " + max + "]"));
			}
		} catch (Exception e) {
			response.addError(new Error(this, param, e.getMessage()));
		}
		return response;
	}
	
	

}

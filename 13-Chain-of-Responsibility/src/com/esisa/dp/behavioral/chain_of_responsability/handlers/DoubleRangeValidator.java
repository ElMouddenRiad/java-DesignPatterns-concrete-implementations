package com.esisa.dp.behavioral.chain_of_responsability.handlers;

import com.esisa.dp.behavioral.chain_of_responsability.Error;
import com.esisa.dp.behavioral.chain_of_responsability.Handler;
import com.esisa.dp.behavioral.chain_of_responsability.Request;
import com.esisa.dp.behavioral.chain_of_responsability.Response;

// 13 : 3eme ConcreteHandler pour verifier si le prix de type Double est valide
public class DoubleRangeValidator extends Handler {
	private String param;
	private int min,max;
	
	

	public DoubleRangeValidator(String param, int min, int max) {
		super();
		this.param = param;
		this.min = min;
		this.max = max;
	}



	@Override
	public Response handleRequest(Request request) {
		String value = request.getParameter(param);
		Response response = next(request);
		if(value == null) {
			response.addError(new Error(this, param, "Not Found"));
			return response;
		}
		
		try {
			Double v = Double.parseDouble(value);
			if (v >= min && v <= max) {
				response.addModel(param, v);
				return response;
			}
			else {
				response.addError(new Error(this, param, "Not in range [" + min + " - " + max + "]"));
			}
		} catch (Exception e) {
			response.addError(new Error(this, param, e.getMessage()));
		}
		return response;
	}

}

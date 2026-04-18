package com.esisa.dp.behavioral.chain_of_responsability.handlers;

import com.esisa.dp.behavioral.chain_of_responsability.Error;
import com.esisa.dp.behavioral.chain_of_responsability.Handler;
import com.esisa.dp.behavioral.chain_of_responsability.Request;
import com.esisa.dp.behavioral.chain_of_responsability.Response;

// 14 : 4em ConcreteHandler Conçu pour convertir une date sous forme de chaine en type Date
public class DateConverter extends Handler{
	private String param;

	public DateConverter(String param) {
		super();
		this.param = param;
	}

	@Override
	public Response handleRequest(Request request) {
		String value = request.getParameter(param);
		Response response = next(request);
		if(value == null) {
			response.addError(new Error(this, param, "Not Found"));
			return response;
		}
		
		// Séparer la chaine par les / 
		String t[] = value.split("/");
		try {
			Date date = new Date(Integer.parseInt(t[0]),Integer.parseInt(t[1]), Integer.parseInt(t[2]));
			response.addModel(param, date);
		} catch (Exception e) {
			response.addError(new Error(this, param, e.getMessage()));
		}
		
		return response;
	}

}

package com.esisa.dp.behavioral.chain_of_responsability;

// 7 :
public class Error {
	private Handler source;
	private String param;
	private String message;
	
	public Error(Handler source, String param, String message) {
		super();
		this.source = source;
		this.param = param;
		this.message = message;
	}
	
	public Handler getSource() {
		return source;
	}
	
	public String getParam() {
		return param;
	}
	
	public String getMessage() {
		return message;
	}
	
	@Override
	public String toString() {
		return "## Error from '" + source.getName() + "' Handler, on parameter [" + param + "] : " + message;
	}

}

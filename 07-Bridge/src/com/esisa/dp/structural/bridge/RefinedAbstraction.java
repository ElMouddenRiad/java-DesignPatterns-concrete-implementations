package com.esisa.dp.structural.bridge;

public class RefinedAbstraction extends Abstraction{

	public RefinedAbstraction() {
		
	}

	@Override
	public void log(String message) {
		super.log(message + " (" + Thread.currentThread().getName()+ ")");
	}
}

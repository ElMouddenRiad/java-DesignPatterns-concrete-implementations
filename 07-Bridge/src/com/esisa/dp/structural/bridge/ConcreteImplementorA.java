package com.esisa.dp.structural.bridge;

import java.util.GregorianCalendar;

// Implementation utilisant ConsoleLogger
public class ConcreteImplementorA implements Implementor{

	public ConcreteImplementorA() {
		
	}

	@Override
	public void log(String message) {
		GregorianCalendar gc = new GregorianCalendar();
		String time = gc.get(GregorianCalendar.HOUR) + ":"
				+ gc.get(GregorianCalendar.MINUTE) + ":"
				+ gc.get(GregorianCalendar.SECOND) + ":";
		System.out.println("## " + message + " @ " + time);
		
	}
}

package com.esisa.dp.behavioral.Mediator;

public class C extends Colleague{
	
	public C() {
	}
	
	public C(Mediator mediator) {
		super(mediator);
	}

	public void m7() {
		System.out.println("m7()");
		mediator.m6();
	}
	
	public void m8() {
		System.out.println("m8()");
		mediator.m2();
	}
	
	
	public void m9() {
		System.out.println("m9()");
		mediator.m4();
		
	}
}

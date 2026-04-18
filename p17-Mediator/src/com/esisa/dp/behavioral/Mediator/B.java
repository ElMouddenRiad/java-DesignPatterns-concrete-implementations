package com.esisa.dp.behavioral.Mediator;

public class B extends Colleague{
	
	public B() {
	}
	
	public B(Mediator mediator) {
		super(mediator);
	}

	public void m4() {
		System.out.println("m4()");
		mediator.m3();
	}
	
	public void m5() {
		System.out.println("m5()");
		mediator.m7();
	}
	
	
	public void m6() {
		System.out.println("m6()");
		mediator.m8();
	}
}

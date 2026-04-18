package com.esisa.dp.behavioral.Mediator;

// Objet Concret de Collègue
public class A extends Colleague{
	
	public A() {
	}
	
	public A(Mediator mediator) {
		super(mediator);
	}

	public void m1() {
		System.out.println("m1()");
		mediator.m4();
	}
	
	public void m2() {
		System.out.println("m2()");
	}
	
	
	public void m3() {
		System.out.println("m3()");
		mediator.m7();
		mediator.m8();
	}
}

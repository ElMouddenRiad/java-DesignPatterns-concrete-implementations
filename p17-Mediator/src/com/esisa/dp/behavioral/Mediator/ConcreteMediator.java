package com.esisa.dp.behavioral.Mediator;

// Gerer les interactions entre les differents Objets A, B et C
public class ConcreteMediator implements Mediator {
	private A a;
	private B b;
	private C c;
	

	public ConcreteMediator() {
	}
	
	public void setColleague(A a) {
		this.a = a;
	}
	
	public void setColleague(B b) {
		this.b = b;
	}
	
	public void setColleague(C c) {
		this.c = c;
	}
	
	/*
	public void setColleague(Colleague colleague) {
		if (colleague instanceof A) {
			this.a = (A)colleague;
		}
	}
	*/
	
	
	public void m1() {
		a.m1();
	}

	public void m2() {
		a.m2();
	}

	public void m3() {
		a.m3();
	}

	public void m4() {
		b.m4();
	}

	public void m5() {
		b.m5();
	}

	public void m6() {
		b.m6();
	}

	public void m7() {
		c.m7();
	}

	public void m8() {
		c.m8();
	}

	public void m9() {
		c.m9();
	}
}

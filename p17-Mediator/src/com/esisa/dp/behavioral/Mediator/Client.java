package com.esisa.dp.behavioral.Mediator;

// Le client utilise le médiateur et les collègues
public class Client {
	private ConcreteMediator mediator;
	private A a;
	private B b;
	private C c;
	
	public Client() {
		config();
		exp01();
	}
	
	public void config() {
		mediator = new ConcreteMediator() ;
		a = new A(mediator);
		b = new B(mediator);
		c = new C(mediator);
		mediator.setColleague(a);
		mediator.setColleague(b);
		mediator.setColleague(c);
	}
	
	public void exp01()
	{
		mediator.m1();
	}
	
	public static void main(String[] args) {
		new Client();
	}
}

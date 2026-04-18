package com.esisa.dp.structural.bridge;

public class Client {
	private Abstraction abstraction;

	public Client() {
		//exp01();
		exp02();
		//config01();
		config02();
		operations();
	}
	
	void exp01() {
		abstraction = new Abstraction();
	}
	
	void config01() {
		abstraction.setImplementor(new ConcreteImplementorA());
	}
	
	void operations() {
		for (int i = 0; i < 10; i++) {
			abstraction.add();;
			
		}
		for (int i = 0; i < 5; i++) {
			abstraction.remove();;
			
		}
		for (int i = 0; i < 7; i++) {
			abstraction.search();;
			
		}
	}
	
	void config02() {
		abstraction.setImplementor(new ConcreteImplementorB("resources/logs.txt"));
	}
	
	void exp02() {
		abstraction = new RefinedAbstraction();
	}
	
	public static void main(String[] args) {
		new Client();
	}

}

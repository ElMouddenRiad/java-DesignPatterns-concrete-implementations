package com.esisa.dp.creational.prototype;

public class Client {

	public Client() {
		//exp01();
		exp02();
	}
	
	void exp01() {
		Prototype prototype = new Prototype();
		
		Prototype p1 = prototype.clone();
		Prototype p2 = prototype.clone();
		
		System.out.println("prototype = " + prototype);
		System.out.println("p1 = " + p1);
		System.out.println("p2 = " + p2);
		
		p1.setName("p1");
		p2.setName("p2");
		
		System.out.println("Après modification");
		
		System.out.println("prototype = " + prototype);
		System.out.println("p1 = " + p1);
		System.out.println("p2 = " + p2);
	}
	
	void exp02() {
		Prototype prototype = new Prototype();
		
		Prototype p1 = Prototype.newInstance();
		Prototype p2 = Prototype.newInstance();
	
		System.out.println("p1 = " + p1);
		System.out.println("p2 = " + p2);
		
		p1.setName("p1");
		p2.setName("p2");
		
		p1.getDate().setYear(2025);
		
		System.out.println("Après modification");
		
		System.out.println("prototype = " + Prototype.prototype);
		System.out.println("p1 = " + p1);
		System.out.println("p2 = " + p2);
	}
	
	public static void main(String[] args) {
		new Client();
	}

}

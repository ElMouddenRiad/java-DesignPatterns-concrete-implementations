package com.esisa.dp.creational.singleton;

import java.awt.Toolkit;

public class Client {
	
	

	public Client() {
		//exp01();
		exp02();
		//KnownUses();
	}
	
	void exp01() {
		Singleton s1 = Singleton.getInstance();
		Singleton s2 = Singleton.getInstance();
		System.out.println("s1 = " + s1);
		System.out.println("s2 = " + s2);
	}
	
	void exp02() {
		Singleton s1 = Singleton.getInstance(100 , "database");
		Singleton s2 = Singleton.getInstance();
		System.out.println("s1 = " + s1);
		System.out.println("s2 = " + s2);
		s1.setId(250);
		System.out.println("s1 = " + s1);
		System.out.println("s2 = " + s2);
	}
	
	void KnownUses() { // Utilisation Remarquable
		Toolkit tk1 = Toolkit.getDefaultToolkit();
		Toolkit tk2 = Toolkit.getDefaultToolkit();
		System.out.println(tk1);
		System.out.println(tk2);
		
		System.out.println("De type : " + tk1.getClass().getSimpleName());
	}

	public static void main(String[] args) {
		new Client();
	}
}

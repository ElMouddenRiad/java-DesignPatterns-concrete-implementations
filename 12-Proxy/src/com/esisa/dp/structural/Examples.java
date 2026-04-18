package com.esisa.dp.structural;

import java.util.List;

import com.esisa.dp.structural.decorator.AccessControlProxy;
import com.esisa.dp.structural.decorator.LoggingProxy;

public class Examples {
	private Subject subject;
	private Client clients[];
	
	public Examples() {
		//exp01();
		exp02();
		exp03();
		exp04();
		createClients();
		viewResult();
	}
	
	void exp01() {
		subject = new RealSubject(); // Instance directe de RealSubject donc pas de sychronisation de run appliquée 
	}
	
	void exp02() {
		subject = new SynchronizationProxy(new RealSubject()); // Application du proxy de sychronisation sur RealSubject
	}
	
	void exp03() {
		subject = new LoggingProxy(subject); // Ajouter une couche de journalisation sur le subject
	}
	
	void exp04() {
		subject = new AccessControlProxy(subject); // Ajout de permissions sur les clients
	}
	
	// Creer plusieurs clients pour intéragir avec le Subject
	void createClients() {
		String roles[] = {"Admin", "Manager", "User"};
		clients = new Client[roles.length];
		for (int i = 0; i < clients.length; i++) {
			clients[i] = new Client(roles[i], subject);
			clients[i].start();
		}
	}
	
	// Afficher les résultats après execution
	void viewResult() {
		for (int i = 0; i < clients.length; i++) {
			try {
				clients[i].join();
			} catch (Exception e) {}
		}
		
		List<String> data = subject.selectAll();
		System.out.println( "Taille : " + data.size());
		System.out.println("Données : " + data);
	}
	
	public static void main(String[] args) {
		new Examples();
	}
}

package com.esisa.dp.structural.bridge;
import java.io.PrintWriter;
import java.util.LinkedList;
import java.util.List;

// Implementation utilisant PrintWriter sur un fichier text
public class ConcreteImplementorB implements Implementor{
	private String target;
	private List<String> messages;
	
	
	public ConcreteImplementorB(String target) {
		this.target = target;
		messages = new LinkedList<String>();
	}



	@Override
	public void log(String message) {
		messages.add(message);
		try {
			PrintWriter out = new PrintWriter(target);
			for (String msg : messages) {
				out.println(msg);
			}
			out.close();
		} catch (Exception e) {
			System.out.println("Erreur : " + e.getMessage());
		}	
	}
}

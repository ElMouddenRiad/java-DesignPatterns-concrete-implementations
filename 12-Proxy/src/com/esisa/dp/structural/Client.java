package com.esisa.dp.structural;

// 3 : Chaque Client est un Thread et donc l'execution simultanée pause problème si RealSubject n'est pas sychronisé
public class Client extends Thread{
	private String role; // ???
	private Subject subject;
	
	public Client(String name, Subject subject) {
		super(name);
		this.subject = subject;
	}
	
	//4 :
	@Override
	public void run() {
		// Inserer 10 chaines aléatoires de 3 lettres Majuscules générées par item()
		for (int i = 0; i < 10; i++) {
			subject.insert(item());
			pause();
		}
		
		// 6 :
		subject.update(index(), item()); // met à jour un element avec un index aléatoire avec une nouvelle chaine
		for (int i = 0; i < 3; i++) { // supprime 3 éléments avec des index aléatoires
			subject.delete(index());
			pause();
		}
	}
	
	// 5:
	private String item() {
		// Générer une chaine de 3 lettres majuscules
		String s = "";
		for (int i = 0; i < 3; i++) {
			s += (char)('A' + (int)(Math.random() * 26));
			
		}	
		return s;
	}
	
	
	// Sélectionner un index aléatoire des éléments du subject
	private int index() {
		return (int)(Math.random() * subject.size());
	}
	
	private void pause() {
		try {
			Thread.sleep(100);
		} catch (Exception e) {
			
		}
	}
}

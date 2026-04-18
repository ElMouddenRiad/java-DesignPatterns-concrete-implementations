package com.esisa.dp.behavioral.command;

import javax.swing.JButton;

// 5 : Invoker ou bien Sender se charge d'initier la demande  comme commande (objet) et demande l'execution de la commande
public class Invoker extends JButton{
	private static final long serialVersionUID = 1L;
	
	private Command command;
	
	
	
	public Invoker(String label) {
		super(label);
		
		// 8 :
		
		//command = new EmptyCommand();
		// Commande vide par defaut
		command = () -> {};
		
		// Lambda Expression : implementation utilisant arrow function
		/*addActionListener(e -> {
			if (command != null) command.execute();
		});
				*/
		
		// 9 : On peut simplifier l'écriture :
		addActionListener(e -> command.execute());
	}



	public void setCommand(Command command) {
		this.command = command;
	}

}

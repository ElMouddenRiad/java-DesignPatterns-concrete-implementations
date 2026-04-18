package com.esisa.dp.behavioral.command.commands;

import com.esisa.dp.behavioral.command.Command;
import com.esisa.dp.behavioral.command.Receiver;

// 4 : les actions de Receiver (lien d'aggréagation)
public class CopyCommand implements Command{
	private Receiver receiver;

	public CopyCommand(Receiver receiver) {
		super();
		this.receiver = receiver;
	}

	@Override
	public void execute() {
		// Exécuter l'action copy sur le Receiver
		receiver.copy();
		
	}
}

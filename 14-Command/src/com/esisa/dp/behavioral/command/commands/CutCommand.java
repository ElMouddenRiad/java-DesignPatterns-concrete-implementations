package com.esisa.dp.behavioral.command.commands;

import com.esisa.dp.behavioral.command.Command;
import com.esisa.dp.behavioral.command.Receiver;

public class CutCommand implements Command{
	private Receiver receiver;

	public CutCommand(Receiver receiver) {
		super();
		this.receiver = receiver;
	}

	@Override
	public void execute() {
		receiver.cut();
		
	}

}

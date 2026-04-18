package com.esisa.dp.behavioral.command.commands;

import com.esisa.dp.behavioral.command.Command;
import com.esisa.dp.behavioral.command.Receiver;

public class ClearCommand implements Command{
	private Receiver receiver;
	
	

	public ClearCommand(Receiver receiver) {
		super();
		this.receiver = receiver;
	}
	
	@Override
	public void execute() {
		receiver.clear();
	}

}

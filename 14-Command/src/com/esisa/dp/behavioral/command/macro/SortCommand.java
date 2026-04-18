package com.esisa.dp.behavioral.command.macro;

import com.esisa.dp.behavioral.command.Command;

public class SortCommand implements Command {
	private Receiver receiver;
	
	public SortCommand(Receiver receiver) {
		super();
		this.receiver = receiver;
	}

	@Override
	public void execute() {
		receiver.sort();
	}

}

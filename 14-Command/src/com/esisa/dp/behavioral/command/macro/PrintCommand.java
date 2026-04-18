package com.esisa.dp.behavioral.command.macro;

import com.esisa.dp.behavioral.command.Command;

public class PrintCommand implements Command{
	private Receiver receiver;
	
	public PrintCommand(Receiver receiver) {
		super();
		this.receiver = receiver;
	}

	@Override
	public void execute() {
		receiver.print();
	}

}

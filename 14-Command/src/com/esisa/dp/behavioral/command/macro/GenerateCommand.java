package com.esisa.dp.behavioral.command.macro;

import com.esisa.dp.behavioral.command.Command;

public class GenerateCommand implements Command{
	private Receiver receiver;
	private int number;
	
	public GenerateCommand(Receiver receiver, int number) {
		super();
		this.receiver = receiver;
		this.number = number;
	}

	@Override
	public void execute() {
		receiver.generate(number);
	}

}

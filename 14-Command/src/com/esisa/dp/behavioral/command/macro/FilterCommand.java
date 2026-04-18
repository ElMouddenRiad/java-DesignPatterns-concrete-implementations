package com.esisa.dp.behavioral.command.macro;

import java.util.function.Predicate;

import com.esisa.dp.behavioral.command.Command;

public class FilterCommand implements Command {
	private Receiver receiver;
	private Predicate<Integer> predicate;
	
	public FilterCommand(Receiver receiver) {
		super();
		this.receiver = receiver;
		this.predicate = e -> e % 2 ==0;
	}

	@Override
	public void execute() {
		receiver.filter(predicate);
	}

}

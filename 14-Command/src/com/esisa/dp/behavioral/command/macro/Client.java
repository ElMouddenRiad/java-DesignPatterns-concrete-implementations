package com.esisa.dp.behavioral.command.macro;

import com.esisa.dp.behavioral.command.Command;

public class Client {
	private Receiver receiver;
	private Command generate, filter, sort, print;
	
	public Client() {
		init();
		exp01();
	}

	void init() {
		receiver = new Receiver();
		generate = new GenerateCommand(receiver, 20);
		filter = new FilterCommand(receiver);
		sort = new SortCommand(receiver);
		print = new PrintCommand(receiver);
	}
	
	void exp01() {
		// Executer séquentiellement les macro-commands
		generate.execute();
		filter.execute();
		sort.execute();
		print.execute();
	}
	
	public static void main(String[] args) {
		new Client();
	}
}

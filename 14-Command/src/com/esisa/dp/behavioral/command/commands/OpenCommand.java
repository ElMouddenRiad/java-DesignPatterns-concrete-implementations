package com.esisa.dp.behavioral.command.commands;

import javax.swing.JFileChooser;

import com.esisa.dp.behavioral.command.Command;
import com.esisa.dp.behavioral.command.Receiver;

// 12 :
public class OpenCommand implements Command {
	private Receiver receiver;
	private String source; // State
	
	public OpenCommand(Receiver receiver) {
		super();
		this.receiver = receiver;
	}

	@Override
	public void execute() {
		JFileChooser f = new JFileChooser(".");
		f.showOpenDialog(null);
		source = f.getSelectedFile().getPath();
		receiver.open(source);
	}
	
	public String getSource() {
		return source;
	}
}

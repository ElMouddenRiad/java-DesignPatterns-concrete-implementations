package com.esisa.dp.behavioral.command;

import java.awt.FlowLayout;
import java.util.Hashtable;
import java.util.Set;

import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import com.esisa.dp.behavioral.command.commands.ClearCommand;
import com.esisa.dp.behavioral.command.commands.CopyCommand;
import com.esisa.dp.behavioral.command.commands.CutCommand;
import com.esisa.dp.behavioral.command.commands.OpenCommand;
import com.esisa.dp.behavioral.command.commands.PasteCommand;

// 2 :
public class Client extends JFrame{
	private static final long serialVersionUID = 1L;
	
	// 10 :
	private Invoker invoker;
	
	private Receiver receiver;
	
	// 1 :
	private Hashtable<String, Command> commands;

	public Client() {
		init();
		config();
	}
	
	void init() {
		// Initialiser en créant les instances Invoker Receiver et les ConcreteCommands
		invoker = new Invoker("Invoker");
		receiver = new Receiver("Design Pattern Command", 10, 40);
		//invoker.setCommand(new ClearCommand(receiver));
		
		commands = new Hashtable<String, Command>();
		commands.put("Copy", new CopyCommand(receiver));
		commands.put("Cut", new CutCommand(receiver));
		commands.put("Paste", new PasteCommand(receiver));
		commands.put("Clear", new ClearCommand(receiver));	
		commands.put("Open", new OpenCommand(receiver));
	}
	
	void config() {
		getContentPane().add("Center", receiver);
		getContentPane().add("South", invoker);
		JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
		p.add(new JLabel("Commands : "));
		getContentPane().add("North", p);
		Set<String> keys = commands.keySet();
		ButtonGroup group = new ButtonGroup();
		for (String key : keys) {
			JRadioButton b = new JRadioButton(key);
			p.add(b);
			group.add(b);
			// Associer chaque action à la clé 
			b.addActionListener(e -> invoker.setCommand(commands.get(key)));
		}
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		pack();
		setLocationRelativeTo(null);
		setVisible(true);
	}

	public static void main(String[] args) {
		new Client();
	}
}

package com.esisa.dp.behavioral.Mediator.sample;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;

public class Client extends JFrame{
	private static final long serialVersionUID = 1L;

	//Colleagues
	private Buttons buttons;
	private TextField textField;
	private ListBox listbox;
	
	// 4 : Mediator
	private SwingMediator mediator;
	
	public Client() {
		init();
		config();
	}
	
	private void init() {
		mediator = new SwingMediator();
		
		// 9 : utiliser à base de mediator
		
		buttons = new Buttons(mediator);
		textField = new TextField(mediator);
		listbox = new ListBox(mediator);
		
		mediator.setColleague(textField);
		mediator.setColleague(listbox);
		mediator.setColleague(buttons);
		
	}
	
	private void config() {
		JPanel p = (JPanel)getContentPane();
		p.setBorder(new CompoundBorder(
				new EmptyBorder(20, 20, 20, 20),
				new CompoundBorder(
					new EtchedBorder(),
					new EmptyBorder(10, 10, 10, 10)
					)
				));
		p.add("North", textField);
		p.add("Center", listbox);
		p.add("South", buttons);	
		pack();
		setTitle("Mediator Patterns");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setVisible(true);
	}
	
	public static void main(String[] args) {
		new Client();
	}
}

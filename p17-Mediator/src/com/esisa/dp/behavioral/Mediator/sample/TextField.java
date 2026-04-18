package com.esisa.dp.behavioral.Mediator.sample;


// 1er collègue
import java.awt.BorderLayout;
import java.awt.Label;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JTextField;

public class TextField extends Colleague implements KeyListener{
	private static final long serialVersionUID = 1L;
	
	private JTextField text;
	/*
	public TextField() {
		this(null);
	}
	
	// 5 : generer constructor from superclass pour mediator parameter

	public TextField(Mediator mediator) {
		super(mediator);
		text = new JTextField();
		setLayout(new BorderLayout());
		add("North", new Label("Design Patterns"));
		add("South", text);
		text.addKeyListener(this);
	}
	*/
	
	// 6 : ou bien
	public TextField() {
		text = new JTextField();
		setLayout(new BorderLayout());
		add("North", new Label("Design Patterns"));
		add("South", text);
		text.addKeyListener(this);
	}

	public TextField(Mediator mediator) {
		this();
		super.mediator=mediator;
	}

	public void setText(String text) 
	{
		this.text.setText(text);
	}
	
	public String getText() {
		return text.getText();
	}
	
	public void clear() {
		this.setText("");
	}
	
	@Override
	public void keyTyped(KeyEvent e) {
		if (text.getText().trim().equals("")) {
			mediator.disable("Add");
		}
		else {
			mediator.enable("Add");
		}
	}

	@Override
	public void keyPressed(KeyEvent e) {
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		if (text.getText().trim().equals("")) {
			mediator.disable("Add");
		}
		else {
			mediator.enable("Add");
		}
	}
	
}

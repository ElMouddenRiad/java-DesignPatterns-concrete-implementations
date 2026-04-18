package com.esisa.dp.behavioral.Mediator.sample;

import javax.swing.JPanel;

public class Colleague  extends JPanel{
	private static final long serialVersionUID = 1L;
	
	protected Mediator mediator;
	
	public Colleague() {
	}
	
	public Colleague(Mediator mediator) {
		super();
		this.mediator = mediator;
	}

	public void setMediator(Mediator mediator) {
		this.mediator = mediator;
	}
	
	public Mediator getMediator() {
		return mediator;
	}
}

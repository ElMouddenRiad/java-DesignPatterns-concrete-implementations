package com.esisa.dp.behavioral.Mediator.sample;


// 3 eme colègue
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Hashtable;
import javax.swing.JButton;

public class Buttons extends Colleague implements ActionListener {
	private static final long serialVersionUID = 1L;

	private Hashtable<String, JButton> buttons;
	
	public Buttons() {
		this.buttons = new Hashtable<String, JButton>();
		JButton buttons[] = {new JButton("Add"), new JButton("Remove")};
		
		for (JButton b : buttons) {
			add(b);
			b.addActionListener(this);
			b.setEnabled(false);
			this.buttons.put(b.getText(), b);
			b.setPreferredSize(new Dimension(120, 25));
		}
	}
	
	// 8 :
	public Buttons(Mediator mediator) {
		this();
		super.mediator = mediator;
	}

	public void enable(String key) {
		buttons.get(key).setEnabled(true);
	}

	public void disable(String key) {
		buttons.get(key).setEnabled(false);

	}
	@Override
	public void actionPerformed(ActionEvent e) {
		JButton src = (JButton) e.getSource();
		if (src.getText().equals("Add")) {
			mediator.addItem(mediator.getText().trim());
			mediator.setText("");
			mediator.disable("Add");
		}
		else if (src.getText().equals("Remove")) {
			int index = mediator.getSelectedIndex();
			if ( index >=0 ) {
				mediator.removeItem(index);
				mediator.setText("");
				mediator.disable("Remove");
			}
		}
	}
}

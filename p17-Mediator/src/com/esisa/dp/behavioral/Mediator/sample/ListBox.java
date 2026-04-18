package com.esisa.dp.behavioral.Mediator.sample;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollPane;

// 2 ème collègue
public class ListBox extends Colleague implements MouseListener{
	private static final long serialVersionUID = 1L;

	private JList<String> view;
	private DefaultListModel<String> model;
	
	public ListBox() {
		setLayout(new BorderLayout());
		add("North", new JLabel("Design Patterns List : "));
		model = new DefaultListModel<String>();
		view = new JList<String>(model);
		view.addMouseListener(this);
		add("Center" , new JScrollPane(view));
	}
	
	// 7 :
	public ListBox(Mediator mediator) {
		this();
		super.mediator=mediator;
	}

	@Override
	public Dimension getPreferredSize() {
		return new Dimension(400, 200);
	}

	public void addItem(String item) {
		model.addElement(item);
	}
	
	public int getSelectedIndex() {
		return view.getSelectedIndex();
	}

	public String getSelectedItem() {
		return view.getSelectedValue();
	}
	
	public void removeItem(int index)
	{
		model.remove(index);
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
		if (view.getSelectedIndex() >= 0) {
			mediator.enable("Remove");
			mediator.setText(view.getSelectedValue());
			mediator.enable("Add");
		}
		else {
			mediator.disable("Remove");
		}
	}

	@Override
	public void mousePressed(MouseEvent e) {
	}

	@Override
	public void mouseReleased(MouseEvent e) {}

	@Override
	public void mouseEntered(MouseEvent e) {}

	@Override
	public void mouseExited(MouseEvent e) {}
}

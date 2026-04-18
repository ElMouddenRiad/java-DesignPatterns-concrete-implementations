package com.esisa.dp.behavioral.Mediator.sample;

public interface Mediator {
	public void setText(String text);
	public String getText();
	public void clear();
	
	void addItem(String item);
	int getSelectedIndex();
	String getSelectedItem();
	void removeItem(int index);
	
	void enable(String key);
	void disable(String key);
}

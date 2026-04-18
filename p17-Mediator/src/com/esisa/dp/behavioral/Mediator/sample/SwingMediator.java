package com.esisa.dp.behavioral.Mediator.sample;

// 1 : Concrete Mediator
public class SwingMediator implements Mediator {
	private TextField textField;
	private ListBox listBox;
	private Buttons buttons;
	
	public SwingMediator() {
	}

	// 2 : delegate methods
	// 3 : renommer tout à setColleague
	
	public void setColleague(TextField textField) {
		this.textField = textField;
	}

	public void setColleague(ListBox listBox) {
		this.listBox = listBox;
	}

	public void setColleague(Buttons buttons) {
		this.buttons = buttons;
	}

	public void setText(String text) {
		textField.setText(text);
	}

	public String getText() {
		return textField.getText();
	}

	public void clear() {
		textField.clear();
	}

	public void addItem(String item) {
		listBox.addItem(item);
	}

	public int getSelectedIndex() {
		return listBox.getSelectedIndex();
	}

	public String getSelectedItem() {
		return listBox.getSelectedItem();
	}

	public void removeItem(int index) {
		listBox.removeItem(index);
	}

	public void enable(String key) {
		buttons.enable(key);
	}

	public void disable(String key) {
		buttons.disable(key);
	}

	
}

package com.esisa.dp.structural.composite;

import java.util.List;
import java.util.Vector;

import com.esisa.dp.structural.composite.factory.Factory;

public class Composite extends Component{
	private List<Component> children;
	
	public Composite() {
		children = new Vector<Component>();
	}

	
	public Composite(String name) {
		super(name);
		children = new Vector<Component>();
	}


	// Redéfintion des méthodes de composition : add, remove, get et size
	@Override
	public void add(Component component) {
		children.add(component);
	}
	
	@Override
	public Component remove(int index) {
		return children.remove(index);
	}
	
	@Override
	public Component get(int index) {
		return children.get(index);
	}
	
	@Override
	public int size() {
		return children.size();
	}
	
	// Appel Récursif
	@Override
	public void operation() {
		System.out.println("<" + getName() + ">");
		for (Component child : children) {
			child.operation();
		}
		
	}

	// Création du composite
	@Override
	public Object construct() {
		return factory.createComposite(this);
	}

	
	// Appel récursif
	@Override
	public void setFactory(Factory factory) {
		super.factory = factory;
		for (Component child : children) {
			child.setFactory(factory);
		}
	}
	
	public List<Component> getChildren() {
		return children;
	}
}

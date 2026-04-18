package com.esisa.dp.structural.composite;

public class Leaf extends Component {

	public Leaf() {
		
	}
	
	public Leaf(String name) {
		super(name);
	}
	
	@Override
	public void operation() {
		System.out.println("--" + getName());
	}

	@Override
	public Object construct() {
		return factory.createLeaf(this);
	}

}

package com.esisa.dp.structural.adapter.object_adapter;

import com.esisa.dp.structural.adapter.Adaptee1;
import com.esisa.dp.structural.adapter.Target;

public class ObjectAdapter1 implements Target{
	private Adaptee1 a;
	
	public ObjectAdapter1(Adaptee1 a) {
		super();
		this.a = a;
	}

	@Override
	public void log() {
		a.print();
	}

}

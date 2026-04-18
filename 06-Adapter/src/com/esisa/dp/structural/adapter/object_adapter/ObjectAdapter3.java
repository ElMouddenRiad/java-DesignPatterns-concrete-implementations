package com.esisa.dp.structural.adapter.object_adapter;

import com.esisa.dp.structural.adapter.Adaptee3;
import com.esisa.dp.structural.adapter.Target;

public class ObjectAdapter3 implements Target{
	private Adaptee3 a;

	public ObjectAdapter3(Adaptee3 a) {
		super();
		this.a = a;
	}

	@Override
	public void log() {
		a.write();
		
	}

}

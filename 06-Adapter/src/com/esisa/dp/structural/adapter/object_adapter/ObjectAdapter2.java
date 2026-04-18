package com.esisa.dp.structural.adapter.object_adapter;

import com.esisa.dp.structural.adapter.Adaptee2;
import com.esisa.dp.structural.adapter.Target;

public class ObjectAdapter2 implements Target {
	private Adaptee2 a;
	
	public ObjectAdapter2(Adaptee2 a){
		super();
		this.a = a;
	}

	@Override
	public void log() {
		a.log();	
	}

}

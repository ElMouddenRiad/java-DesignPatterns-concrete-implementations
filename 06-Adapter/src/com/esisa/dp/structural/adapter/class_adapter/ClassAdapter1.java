package com.esisa.dp.structural.adapter.class_adapter;

import com.esisa.dp.structural.adapter.Adaptee1;
import com.esisa.dp.structural.adapter.Target;

public class ClassAdapter1 extends Adaptee1 implements Target {

	public ClassAdapter1() {
	}

	@Override
	public void log() {
		print();
	}
	


}

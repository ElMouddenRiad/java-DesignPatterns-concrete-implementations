package com.esisa.dp.structural.adapter.class_adapter;

import com.esisa.dp.structural.adapter.Adaptee3;
import com.esisa.dp.structural.adapter.Target;

public class ClassAdapter3 extends Adaptee3 implements Target{

	public ClassAdapter3() {
	}

	@Override
	public void log() {
		write();
	}

}

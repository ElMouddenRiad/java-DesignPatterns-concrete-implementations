package com.esisa.dp.structural.adapter;

import com.esisa.dp.structural.adapter.class_adapter.ClassAdapter1;
import com.esisa.dp.structural.adapter.class_adapter.ClassAdapter2;
import com.esisa.dp.structural.adapter.class_adapter.ClassAdapter3;
import com.esisa.dp.structural.adapter.object_adapter.ObjectAdapter1;
import com.esisa.dp.structural.adapter.object_adapter.ObjectAdapter2;
import com.esisa.dp.structural.adapter.object_adapter.ObjectAdapter3;

public class Examples {

	public Examples() {
		//exp01();
		//exp02();
		exp03();
	}
	
	void exp01() {
		Client client = new Client();
		client.handlesolution1(new Object[] {
				new Adaptee1(),
				new Adaptee1(),
				new Adaptee2(),
				new Adaptee1(),
				new Adaptee3(),
				new Adaptee3(),
				new Adaptee1(),
				new Adaptee2(),
				new Adaptee2(),
		});
	}
	
	void exp02() {
		Client client = new Client();
		client.handle(new Target[] {
				new ClassAdapter1(),
				new ClassAdapter1(),
				new ClassAdapter2(),
				new ClassAdapter1(),
				new ClassAdapter3(),
				new ClassAdapter3(),
				new ClassAdapter1(),
				new ClassAdapter2(),
				new ClassAdapter2(),
		});
	}
	
	void exp03() {
		Client client = new Client();
		client.handle(new Target[] {
				new ObjectAdapter1(new Adaptee1()),
				new ObjectAdapter1(new Adaptee1()),
				new ObjectAdapter2(new Adaptee2()),
				new ObjectAdapter1(new Adaptee1()),
				new ObjectAdapter3(new Adaptee3()),
				new ObjectAdapter3(new Adaptee3()),
				new ObjectAdapter1(new Adaptee1()),
				new ObjectAdapter2(new Adaptee2()),
				new ObjectAdapter2(new Adaptee2()),
		});
	}
	
	public static void main(String[] args) {
		new Examples();
	}

}

package com.esisa.dp.behavioral.command.macro;

import java.util.LinkedList;
import java.util.List;
import java.util.function.Predicate;

// 13 :
public class Receiver {
	private List<Integer> data;
	
	public Receiver() {
		generate(10);
	}
	
	public void generate(int n) {
		data = new LinkedList<Integer>();
		for (int i = 0; i < n; i++) {
			data.add((int)(Math.random() * 9000) + 1000);
		}
	}
	
	public void filter(Predicate<Integer> predicate) {
		LinkedList<Integer> result = new LinkedList<Integer>();
		for (Integer item : data) {
			if (predicate.test(item)) {
				result.add(item);
			}
		}
		data = result;
	}
	
	public void sort() {
		data.sort((e1, e2) -> {
			if (e1 < e2) return -1;
			if (e2 < e1) return 1;
			return 0;
		});
	}
	
	public void print() {
		for (Integer item : data) {
			System.out.println(item);
		}
	}
}

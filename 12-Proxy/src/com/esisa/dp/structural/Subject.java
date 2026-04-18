package com.esisa.dp.structural;

import java.util.List;

// 1 : L'interface qui permettera d'accèder au RealSubject selon des méthodes qui pourront etre utilisées par le client
public interface Subject {
	public void insert(String item);
	public void update(int index, String item);
	public String delete(int index);
	public String select(int index);
	public List<String> selectAll();
	public int size();
}

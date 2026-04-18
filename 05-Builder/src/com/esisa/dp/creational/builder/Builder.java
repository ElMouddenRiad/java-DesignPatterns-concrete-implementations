package com.esisa.dp.creational.builder;

public interface Builder {
	public void init();
	public void setRow(String...row);
	public void filter(String keyword);
	public void construct();
	
	public Object getResult();
}

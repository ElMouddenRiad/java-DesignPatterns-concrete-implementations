package com.esisa.dp.structural.facade;

import java.util.List;

public class Client {

	public Client() {
		exp01();
	}
	
	void exp01() {
		AuthorsParser parser = new AuthorsParser("resources/authors.xml");
		List<Author> authors = parser.parse();
		for (Author author : authors) {
			System.out.println(author);
		}
	}
	
	public static void main(String[] args) {
		new Client();
	}

}

package com.esisa.dp.structural.facade;

import java.util.List;
import java.util.Vector;

/*
 * Parseur XML pour le document authors.xml
 * + DOM : Document Object Model
 * + SAX : Simple Api for Xml
 * + StAX : Streaming Api for Xml
 */
public class AuthorsParser {
	private String source;
	
	public AuthorsParser(String source) {
		this.source = source;
	}
	
	// Mapping XML-Object
	public List<Author> parse() {
		List<Author> authors = new Vector<Author>();
		
		XMLObject xml = new XMLObject(source);
		XMLObject list[] = xml.children();
		for (XMLObject obj : list) {
			Author a = new Author();
			authors.add(a);
			// 3 :
			a.setId(obj.intAttribute("id"));
			
			a.setName(obj.child("name").value());
			a.setCountry(obj.child("country").value());
			a.setTechnology(obj.child("technology").value());
			
			// 4 :
			XMLObject b = obj.child("birthday");
			a.setBirthday(
					new Date(
							b.intAttribute("day"),
							b.intAttribute("month"),
							b.intAttribute("year")
							));
		}
		return authors;
	}

}

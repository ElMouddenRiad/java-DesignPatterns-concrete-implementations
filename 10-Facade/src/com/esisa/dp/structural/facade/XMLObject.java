package com.esisa.dp.structural.facade;

import java.util.List;
import java.util.Vector;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/*
 * La classe Façade
 */
public class XMLObject {
	private Node node;
	
	public XMLObject(String source) {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newDefaultInstance();
		try {
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document document = builder.parse(source);
			node = document.getFirstChild();
			// Récuperer le noeud associé à la source
			while (node.getNodeType() != Node.ELEMENT_NODE) {
				node = node.getNextSibling();
			}
			//System.out.println(node.getNodeName() + ":" + node.getNodeType());
			//System.out.println(Node.ELEMENT_NODE);
		} catch (Exception e) {
			System.out.println("Erreur : " + e.getMessage());
		}
	}

	public XMLObject(Node node) {
		super();
		this.node = node;
	}
	
	// récuperer tous les enfants d'un noeud sous Liste
	public XMLObject[] children() {
		List<XMLObject> nodes = new Vector<>();
		NodeList children = node.getChildNodes();
		int n = children.getLength();
		// boucle pour la première imbrication
		for (int i = 0; i < n; i++) {
			Node child = children.item(i);
			if (child.getNodeType() == Node.ELEMENT_NODE) {
				nodes.add(new XMLObject(child));
			}
		}
		return nodes.toArray(new XMLObject[0]);
	}
	
	
	// récuperer un enfant spécifique
	public XMLObject child(String name) {
		NodeList children = node.getChildNodes();
		int n = children.getLength();

		for (int i = 0; i < n; i++) {
			Node child = children.item(i);
			if (child.getNodeName().equals(name)) {
				return new XMLObject(child);
			}
		}
		return null;
	}
	
	// récuperer la valeur du texte d'un noeud
	public String value() {
		// si le noeud a des fils
		// autre écriture node.hasChildNodes()
		if(node.getChildNodes().getLength() ==1) {
			Node child = node.getFirstChild();
			// si le fils est Text
			if (child.getNodeType() == Node.TEXT_NODE) {
				return node.getFirstChild().getNodeValue();
			}
		}
		return "";
	}
	
	// 1 : récuperer la liste des attributs
	public String attributes(String name) {
		NamedNodeMap attributes = node.getAttributes();
		// récuperer un attribut par son nom
		Node att = attributes.getNamedItem(name);
		// Ou bien utiliser .item mais dangereux avec l'indexation
		if (att != null) {
			return att.getNodeValue();
		}
		return null;
	}
	
	// 2 : récuperer un attribut en valeur int 3 -> AuthorParser
	public int intAttribute(String name) {
		try {
			// récuperer l'attribut sous chaine de carac avec attributes et la parser
			return Integer.parseInt(attributes(name));
		} catch (Exception e) {
			System.out.println("Erreur : " + e.getMessage());
			return -1;
		}
	}
}
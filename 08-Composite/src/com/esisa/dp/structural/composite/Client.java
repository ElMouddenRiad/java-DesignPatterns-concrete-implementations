package com.esisa.dp.structural.composite;

import java.io.File;
import java.io.FileReader;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;

import com.esisa.dp.structural.composite.factory.FileCounterFactory;
import com.esisa.dp.structural.composite.factory.FileListFactory;
import com.esisa.dp.structural.composite.factory.StringFactory;
import com.esisa.dp.structural.composite.factory.TreeNodeFactory;
import com.esisa.dp.structural.composite.fs.FileExplorer;

public class Client {
	private Component root;
	
	public Client() {
		//exp01();
		//exp02();
		exp03();
		//root.operation();
		//construct1();
		//construct2();
		//construct3();
		//construct4();
		construct5();
	}
	
	// Representation en chaines de caractères
	void exp01() {
		Component A, B, C, E, F, G, J;
		A = new Composite("A");
		B = new Composite("B");
		C = new Composite("C");
		E = new Composite("E");
		F = new Composite("F");
		G = new Composite("F");
		J = new Composite("J");
		
		A.add(B);
		A.add(C);
		
		B.add(new Leaf("D"));
		B.add(E);
		B.add(F);
		
		C.add(G);
		
		E.add(new Leaf("H"));
		E.add(new Leaf("I"));
		
		F.add(J);
		F.add(new Leaf("K"));
		
		G.add(new Leaf("L"));
		
		J.add(new Leaf("M"));
		J.add(new Leaf("N"));
		
		root = A;
	}
	/*
	 * Exercice : Utiliser la structure Component/Composite/Leaf
	 * pour la création d'une classe FileSystem permettant
	 * l'extraction du contenu d'un répertoire (avec les sous répertoires)
	 * dans un arbre. On utilisera la classe java.io.File
	 * 
	 * Perspective : Améliorer l'affichage de l'arbre
	 */
	
	// Representation d'une structures de fichiers avec FileExplorer
	void exp02() {
		FileExplorer explorer = new FileExplorer("..");
		root = explorer.getTree();
	}
	
	// Representation d'une structures de fichiers avec FileExplorer avec l'affichage du chemin complet
	void exp03() {
		FileExplorer explorer = new FileExplorer("..", true);
		root = explorer.getTree();
	}

	// Construire des chaines de caractères à base de String Factory pour l'exemple 1
	void construct1() {
		root.setFactory(new StringFactory());
		String representation = (String) root.construct();
		
		System.out.println(representation);
	}
	
	// Construire en utilisant TreeNodeFactory pour une représentation graphique à base de JTree
	void construct2() {
		root.setFactory(new TreeNodeFactory());
		DefaultMutableTreeNode node = (DefaultMutableTreeNode) root.construct();
		
		JTree tree = new JTree(new DefaultTreeModel(node));
		
		JFrame f = new JFrame();
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setContentPane(new JScrollPane(tree));
		f.setSize(800, 500);
		f.setLocationRelativeTo(null);
		f.setVisible(true);
	}
	
	// Construit l'arbre avec un compteur en utilisant FileCounterFactory
	void construct3() {
		root.setFactory(new FileCounterFactory(".java"));
		int n = (int) root.construct();
		
		System.out.println("Nb. de fichiers Java : " + n);
	}
	
	// Construit une liste de fichiers contenant une extension en utilisant FileListFactory
	void construct4() {
		root.setFactory(new FileListFactory(".java"));
		List<String> list = (List<String>)root.construct();
		
		for (String file : list) {
			System.out.println("-" + file);
		}
	}
	
	// Construire une liste contenant un seul fichier spécifique qui sera lu et affiché avec son contenu
	void construct5() {
		root.setFactory(new FileListFactory("Singleton.java"));
		List<String> list = (List<String>)root.construct();
		
		if (list.size() == 0) {
			System.out.println("File Not Found");
		}
		else {
			try {
				File f = new File(list.get(0));
				FileReader in = new FileReader(f);
				char t[] = new char[(int)f.length()];
				System.out.println(f.length());
				int n = in.read(t);
				System.out.println(n);
				String content = new String(t);
				System.out.println(content);
				in.close();
				
			} catch (Exception e) {
				System.out.println("Erreur : " + e.getMessage());
			}
		}
	}
		
	public static void main(String[] args) {
		new Client();
	}

}

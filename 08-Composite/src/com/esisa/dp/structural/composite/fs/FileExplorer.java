package com.esisa.dp.structural.composite.fs;

import java.io.File;

import com.esisa.dp.structural.composite.Component;
import com.esisa.dp.structural.composite.Composite;
import com.esisa.dp.structural.composite.Leaf;


// Explorateur de fichiers pour des structures dynamiques des fichiers
public class FileExplorer {
	private Component tree;
	private boolean fullpath = false;
	
	public FileExplorer(String path) {
		tree = createComponent(new File(path));
	}
	
	public FileExplorer(String path, boolean fullpath) {
		this.fullpath = fullpath;
		tree = createComponent(new File(path));
	}
	
	public Component createComponent(File f) {
		if (f.isDirectory()) {
			// Si fullpath == false les noms Composite et Leaf sont obtenus avec get.Name()
			// Si fullpath == true les noms sont obtenus via getPath()
			Component cmp = fullpath ? new Composite(f.getPath()) : new Composite(f.getName());
			File content[] = f.listFiles();
			for (File file : content) {
				cmp.add(createComponent(file));
			}
			return cmp;
		}
		else { // f.listFiles();
			return fullpath ? new Leaf(f.getPath()) :  new Leaf(f.getName());
		}
	}
	
	public Component getTree() {
		return tree;
	}

}

package com.esisa.dp.behavioral.command;

import java.awt.BorderLayout;
import java.io.File;
import java.io.FileReader;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;

// 1 : La classe qui connait les actions à executer
public class Receiver extends JPanel {
	private static final long serialVersionUID = 1L;
	
	private JTextArea text;

	public Receiver(String title, int rows, int cols) {
		text = new JTextArea(rows, cols);
		setLayout(new BorderLayout());
		add("North", new JLabel(title + " : "));
		add("Center", new JScrollPane(text));
		setBorder(new CompoundBorder(
				new EmptyBorder(20, 20, 20, 20),
				new CompoundBorder(
						new TitledBorder(new EtchedBorder(), " Receiver "),
						new EmptyBorder(20, 20, 20, 20)
						)
				
				));
	}
	
	// Les actions qu'on peut appliquer au Receiver
	public void copy() {
		text.copy();
	}
	
	public void cut() {
		text.cut();
	}
	
	public void paste() {
		text.paste();
	}
	
	public void clear() {
		text.setText("");
	}

	// 11 :
	public void open(String source) {
		// Try with Resources
		try (FileReader in = new FileReader(source)){
			File f = new File(source);
			char t[] = new char[(int) f.length()];
			in.read(t);
			String content = new String(t);
			text.setText(content);
		} catch (Exception e) {
			System.out.println("Erreur : " + e.getMessage());
		}
	}
}

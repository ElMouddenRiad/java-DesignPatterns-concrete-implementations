package com.esisa.dp.structural.flyweight;


import javax.swing.JFrame;

// Le client utilisera les flyweights via la factory et gerera les états extrinsèques (positions x et y) par checkerboard
public class Client extends JFrame {
	private static final long serialVersionUID = 1L;

	private Checkerboard checkerboard;
	private String icons[] = {"Stalker", "Icons", "Guillendesign","Ampeross" ,"Papirus", "Subsurface",
			"Logos"};
	private FlyweightFactory flyweightFactory;
	
	// 5
	public Client() {
		// Initialiser le checkerBoard et l'interface graphique
		checkerboard = new Checkerboard(64, 10, 10);
		getContentPane().add("Center", checkerboard);
		pack();
		setResizable(false);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setVisible(true);
		flyweightFactory = new FlyweightFactory();
		generateFlyweights();
	}
	
	//9 : ajouter des flyweights de manière aléatoire au Damier
	private void generateFlyweights() {
		for (int i = 0; i < 100; i++) {
			// Selectionner une clé (nom d'icone) aléatoirement, pour créer ou réutiliser une icone
			String key = icons[(int) (Math.random() * icons.length)]; // Multiplier le nombre aléatoire par la taille du tableau
			// Et le séléctionner de manière aléatoire avec icons[...]
			Flyweight flyweight = flyweightFactory.getFlyweight(key);
			
			//13 : les flyweights sont ajouté à la liste du damier
			checkerboard.add(flyweight);
			
			//15
			try {
				Thread.sleep(100); // délai entre l'ajout des Flyweights
				System.out.println(">> Requests : " + flyweightFactory.getRequests()
				+ ", Created : " + flyweightFactory.size()
				);
			} catch (Exception e) {
				System.out.println(">> Requests : " + flyweightFactory.getRequests()
				+ ", Created : " + flyweightFactory.size()
				);
			}
		}
	}
	
	public static void main(String[] args) {
		new Client();
	}
}

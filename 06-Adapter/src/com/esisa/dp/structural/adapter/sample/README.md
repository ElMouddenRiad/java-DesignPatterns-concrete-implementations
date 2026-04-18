# Exemple de Code Associé au Design Pattern Adapter

Dans cet exemple, on dispose de 3 classes "Figures" pouvant etre dessinnées sur un objet 
** Graphics **, chacune avec une méthode spécifique :

1. ** Circle **, avec une méthode * draw(Graphics g); *
2. ** Rectangle **, avec une méthode * render(Graphics g); *
3. ** Line **, avec une méthode * dessiner(Graphics g); *

Nous disposons aussi d'une classe ** Screen ** permettant de dessiner les differentes figures.
La classe hérite de ** JPanel ** fournissant les méthodes suivantes :

```
public void add(Shape shape);
protected void paintComponent(Graphics g);
```

Shape est une interface fournissant un seul service : 

```
public void paint(Graphics g);
```

On demande de réaliser une architechture basée sur le Design Pattern Adapter et la solution :  * ClassAdapter *.
Les classes à ajouter sont : ** CircleAdapter **, ** RectangleAdapter ** et ** LineAdapter **.
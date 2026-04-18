# Design Patterns - ESISA (Master 1 SI & IA)

Ce repository regroupe les travaux réalisés pendant le cours de **Design Patterns** en **Master 1 Systèmes d'Information & IA** à l'ESISA.

Année académique de référence : **2025**.

Objectifs de ce repo :
- consolider les concepts GoF avec des implémentations Java concrètes,
- montrer ma capacité à passer de la théorie d'architecture à du code exploitable,
- partager un portfolio technique clair sur GitHub.

## Aperçu

- Langage principal : `Java`
- Organisation : 1 dossier numéroté par pattern
- Approche : exemples exécutables avec classes `Client` et cas d'usage pédagogiques

## Structure du repository

```text
01-Singleton/
02-Prototype/
03-Factory-Method/
04-Abstract-Factory/
05-Builder/
06-Adapter/
07-Bridge/
08-Composite/
09-Decorator/
10-Facade/
11-Flyweigth/
12-Proxy/
13-Chain-of-Responsibility/
14-Command/
p17-Mediator/
```

Chaque module contient en général :
- `src/` : code source
- `bin/` : classes compilées
- `resources/` : fichiers d'entrée pour certains scénarios

## Patterns et exemples implémentés

### 1) Creational Patterns

#### Singleton (`01-Singleton`)
- Intention : garantir une instance unique et un point d'accès global.
- Exemple du repo : `Singleton.getInstance(...)` est appelé plusieurs fois dans `Client` pour montrer que `s1` et `s2` référencent le même objet, puis mutation d'état (`setId`) visible partout.
- Référence : `01-Singleton/src/com/esisa/dp/creational/singleton/Client.java`

#### Prototype (`02-Prototype`)
- Intention : créer des objets par clonage d'un prototype.
- Exemple du repo : clonage via `clone()` et via `Prototype.newInstance()`, puis modification des objets clones pour observer le comportement de copie (dont la date).
- Référence : `02-Prototype/src/com/esisa/dp/creational/prototype/Client.java`

#### Factory Method (`03-Factory-Method`)
- Intention : déléguer la création d'objets à des sous-classes de créateur.
- Exemple du repo : le `Client` choisit `ConcreteCreator1` ou `ConcreteCreator2` pour produire/configurer dynamiquement l'UI sans coupler le code client à une implémentation unique.
- Référence : `03-Factory-Method/src/com/esisa/dp/creational/factory/method/Client.java`

#### Abstract Factory (`04-Abstract-Factory`)
- Intention : créer des familles d'objets liés sans spécifier leurs classes concrètes.
- Exemple du repo : `Client` consomme une `AbstractFactory` pour fabriquer plusieurs produits UI (`createProductA/B/C`) et composer une interface complète (zone texte, catalogue, choix de catégorie).
- Référence : `04-Abstract-Factory/src/com/esisa/dp/creational/abstract_factory/Client.java`

#### Builder (`05-Builder`)
- Intention : séparer la construction d'un objet complexe de sa représentation.
- Exemple du repo : `Director` + `ConcreteBuilder1/2` pour parser `resources/design-patterns.txt` et produire soit une liste de `DesignPattern`, soit un `JTable` selon le builder injecté.
- Référence : `05-Builder/src/com/esisa/dp/creational/builder/Client.java`

### 2) Structural Patterns

#### Adapter (`06-Adapter`)
- Intention : convertir des interfaces incompatibles en une interface cible commune.
- Exemple du repo : comparaison entre approche classique (`instanceof` sur `Adaptee1/2/3`) et approche Adapter avec un tableau de `Target` manipulable uniformément via `target.log()`.
- Référence : `06-Adapter/src/com/esisa/dp/structural/adapter/Client.java`

#### Bridge (`07-Bridge`)
- Intention : découpler abstraction et implémentation pour les faire évoluer indépendamment.
- Exemple du repo : `Abstraction`/`RefinedAbstraction` est connectée à `ConcreteImplementorA` ou `ConcreteImplementorB` (logs fichier), puis opérations `add/remove/search` exécutées sans changer l'abstraction.
- Référence : `07-Bridge/src/com/esisa/dp/structural/bridge/Client.java`

#### Composite (`08-Composite`)
- Intention : traiter uniformément objets simples et compositions d'objets.
- Exemple du repo : construction d'un arbre de fichiers via `FileExplorer`, puis fabrication de représentations différentes avec des factories (`StringFactory`, `TreeNodeFactory`, `FileCounterFactory`, `FileListFactory`).
- Référence : `08-Composite/src/com/esisa/dp/structural/composite/Client.java`

#### Decorator (`09-Decorator`)
- Intention : ajouter dynamiquement des responsabilités à un objet.
- Exemple du repo : empilement de décorateurs (`ScrollPaneDecorator`, `LabelDecorator`, `BorderDecorator`, `TitleDecorator`) autour d'un `ConcreteComponent` pour enrichir progressivement l'interface.
- Référence : `09-Decorator/src/com/esisa/dp/structural/decorator/Client.java`

#### Facade (`10-Facade`)
- Intention : fournir une interface simple à un sous-système complexe.
- Exemple du repo : `AuthorsParser` encapsule la logique de lecture XML (`authors.xml`) et expose une API simple `parse()` renvoyant `List<Author>`.
- Référence : `10-Facade/src/com/esisa/dp/structural/facade/Client.java`

#### Flyweight (`11-Flyweigth`)
- Intention : partager des objets fins pour réduire coût mémoire et création.
- Exemple du repo : `FlyweightFactory` crée/réutilise des icônes par clé, ajoutées aléatoirement dans un damier (`Checkerboard`) en dissociant états intrinsèques/extrinsèques.
- Référence : `11-Flyweigth/src/com/esisa/dp/structural/flyweight/Client.java`

#### Proxy (`12-Proxy`)
- Intention : contrôler l'accès à un objet en interposant des couches.
- Exemple du repo : chaînage de proxies autour de `RealSubject` : `SynchronizationProxy` (thread safety), `LoggingProxy` (journalisation), `AccessControlProxy` (rôles). Plusieurs threads clients exécutent insert/update/delete.
- Référence : `12-Proxy/src/com/esisa/dp/structural/Examples.java`

### 3) Behavioral Patterns

#### Chain of Responsibility (`13-Chain-of-Responsibility`)
- Intention : faire circuler une requête dans une chaîne de traitements.
- Exemple du repo : validation de paramètres HTTP (`id`, `title`, `price`, `date`) via chaînage de handlers (`IntegerValidator`, `StringLengthValidator`, `DoubleRangeValidator`, `DateConverter`) vers un `Response` avec erreurs et modèles.
- Référence : `13-Chain-of-Responsibility/src/com/esisa/dp/behavioral/chain_of_responsability/Client.java`

#### Command (`14-Command`)
- Intention : encapsuler une requête comme objet.
- Exemple du repo : UI pilotant des commandes (`Copy`, `Cut`, `Paste`, `Clear`, `Open`) via `Invoker` et `Receiver`; version macro additionnelle avec exécution séquentielle (`Generate`, `Filter`, `Sort`, `Print`).
- Références :
- `14-Command/src/com/esisa/dp/behavioral/command/Client.java`
- `14-Command/src/com/esisa/dp/behavioral/command/macro/Client.java`

#### Mediator (`p17-Mediator`)
- Intention : centraliser les interactions entre objets collègues.
- Exemple du repo : `ConcreteMediator` coordonne `A/B/C` dans une version conceptuelle; version Swing avec `TextField`, `ListBox` et `Buttons`, orchestration via `SwingMediator`.
- Références :
- `p17-Mediator/src/com/esisa/dp/behavioral/Mediator/Client.java`
- `p17-Mediator/src/com/esisa/dp/behavioral/Mediator/sample/Client.java`

## Compétences mises en avant

- Application pratique de patterns GoF (créationnels, structurels, comportementaux).
- Conception orientée interfaces, faible couplage et forte cohésion.
- Composition de solutions évolutives (patterns combinables : Proxy + Decorator, Command + UI, Composite + Factory).
- Capacité à illustrer chaque pattern avec un cas d'usage concret et exécutable.
- Bonne structuration d'un projet Java pédagogique (packages, modules, ressources, clients de démonstration).

## Lancer un module rapidement

Exemple avec `01-Singleton` (PowerShell) :

```powershell
cd 01-Singleton
javac -d bin src/com/esisa/dp/creational/singleton/*.java
java -cp bin com.esisa.dp.creational.singleton.Client
```

Le même principe s'applique aux autres modules en adaptant :
- le chemin `src/...`
- le package de la classe `Client`

## Positionnement portfolio GitHub

Ce repository montre ma progression en architecture logicielle et ma capacité à produire :
- des implémentations lisibles de concepts de conception,
- des exemples comparatifs entre approches (classique vs pattern),
- un socle réutilisable pour des projets académiques et professionnels.

## English summary

This repository contains my Java implementations of Design Patterns completed during the **Master 1 Information Systems & AI** course at ESISA (reference year: **2025**).

Highlights:
- 15 implemented patterns across creational, structural, and behavioral categories.
- Concrete, runnable examples for each concept with dedicated `Client` classes.
- Focus on software architecture fundamentals: low coupling, clear responsibilities, extensibility, and maintainability.

This project is intended as a technical portfolio artifact to demonstrate practical object-oriented design skills.

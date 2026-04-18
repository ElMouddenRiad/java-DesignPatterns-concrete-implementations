package com.esisa.dp.creational.prototype;

// La classe doit etre Clonnable
public class Prototype implements Cloneable{
	private int id = 100;
	private String name = "prototype";
	private Date date = new Date();
	
	public static final Prototype prototype = new Prototype();
	
	public Prototype() {

	}


	public Prototype(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	
	public Prototype(int id, String name, Date date) {
		super();
		this.id = id;
		this.name = name;
		this.date = date;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}
	
	

	

	public Date getDate() {
		return date;
	}


	public void setDate(Date date) {
		this.date = date;
	}


	@Override
	public String toString() {
		return "Prototype [id=" + id + ", name=" + name + ", date=" + date + "]";
	}


	// Clone pour cloner des objets est de base protected, pour etre accessible, la 
	// visibilité doit etre redéfinie en public
	/*
	 * @Override
	 * 	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
		}
	 */

	@Override
	// il faut aussi changer le type 
	public Prototype clone() {
		//super.clone() doit etre casté car on doit avoir un objet de type Prototype
		//return super.clone();
		Prototype p;
		// Il faut gerer l'exception à l'interieur en contournant par try catch
		try {
			p = (Prototype) super.clone();
			p.date = date.clone();
			return p;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public static Prototype newInstance() {
		return prototype.clone();
	}

}

package com.aitrich.collections.exercise;

public class Country {
	private int id;
	private String name;
	
	public Country(int id, String name) {
		this.id=id;
		this.name=name;
	}
	
	public void setId(int cId) {
		id=cId;
	}
	public int getId() {
		return id;
	}
	
	public void setName(String cName) {
		name=cName;
	}
	public String getName() {
		return name;
	}
	
	@Override
	public String toString() {
		return "CountryID: "+id+
				" ,Country: "+name;
	}

}

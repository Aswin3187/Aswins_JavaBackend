package com.aitrich.collections.exercise;

public class City {
	
	private int id;
	private String name;
	private Country country;
	
	public City(int id, String name, Country country) {
		this.id=id;
		this.name=name;
		this.country=country;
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
	
	public void setCountry(Country c) {
		country=c;
	}
	public Country getCountry() {
		return country;
	}
	
	@Override
	public String toString() {
		return "CityID: "+id+
				" ,CityName: "+name+
				" ,Country: "+country.getName();
	}

}

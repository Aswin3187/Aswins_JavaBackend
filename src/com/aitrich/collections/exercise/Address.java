package com.aitrich.collections.exercise;

public class Address {
	
	private int roomNo;
	private String building;
	private String street;
	private City city;
	private Country country;
	private String phone;
	private String email;
	
	public Address(int roomNo, String building, String street, City city,Country country, String phone, String email) {
		this.roomNo=roomNo;
		this.building=building;
		this.street=street;
		this.city=city;
		this.country=country;
		this.phone=phone;
		this.email=email;
	}
	
	public void setRoomNo(int num) {
		roomNo=num;
	}
	public int getRoomNo() {
		return roomNo;
	}
	
	public void setBuilding(String build) {
		building=build;
	}
	public String getBuilding() {
		return building;
	}
	
	public void setStreet(String st) {
		street=st;
	}
	public String getStreet() {
		return street;
	}
	
	public void setCity(City c) {
		city=c;
	}
	public City getCity() {
		return city;
	}
	
	public void setCountry(Country c) {
		country=c;
	}
	public Country getCountry() {
		return country;
	}
	
	public void setPhone(String ph) {
		phone=ph;
	}
	public String getPhone() {
		return phone;
	}
	
	public void setEmail(String mail) {
		email=mail;
	}
	public String getEmail() {
		return email;
	}
	
	@Override
	public String toString() {
		return "RoomNo: "+roomNo+
				" ,Building: "+building+
				" ,Street: "+street+
				" ,City: "+city.getName()+
				" ,Country: "+country.getName()+
				" ,PhoneNo: "+phone+
				" ,Email: "+email;
	}

}

package com.aitrich.collections.exercise;

public class Person {
	private String firstName;
	private String lastName;
	private String dateOfBirth;
	private Address homeAddress;
	private Address workAddress;
	
	public Person(String firstName, String lastName, String dateOfBirth, Address homeAddress, Address workAddress) {
		this.firstName=firstName;
		this.lastName=lastName;
		this.dateOfBirth=dateOfBirth;
		this.homeAddress=homeAddress;
		this.workAddress=workAddress;
	}
	
	public void setFirstName(String name) {
		firstName=name;
	}
	public String getFirstname() {
		return firstName;
	}
	
	public void setLastName(String name) {
		lastName=name;
	}
	public String getLastName() {
		return lastName;
	}
	
	public void setDateOfBirth(String dob) {
		dateOfBirth=dob;
	}
	public String getDateOfBirth() {
		return dateOfBirth;
	}
	
	public void setHomeAddress(Address address) {
		homeAddress=address;
	}
	public Address getHomeAddress() {
		return homeAddress;
	}
	
	public void setWorkAddress(Address address) {
		workAddress=address;
	}
	public Address getWorkAddress() {
		return workAddress;
	}
	
	@Override
	public boolean equals(Object o) {
		Person p=(Person)o;
		return this.getFirstname().equals(p.getFirstname()) && this.getLastName().equals(p.getLastName()) && this.getHomeAddress().getCity().getName().equals(p.getHomeAddress().getCity().getName());	
	}
	
	public int hashCode() {
		return (getFirstname()+getLastName()+getWorkAddress().getCity().getName()).hashCode();
	}
	
	@Override
	public String toString() {
		return "FirstName: "+firstName+
				" ,LastName: "+lastName+
				" ,DateOfBirth: "+dateOfBirth+
				" ,HomeAddress: "+homeAddress+
				" ,WorkAddress: "+workAddress;
	}
	
}

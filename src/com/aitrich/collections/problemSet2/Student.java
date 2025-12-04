package com.aitrich.collections.problemSet2;

public class Student {
	
	private String id;
	private String name;
	private String department;
	
	public Student(String id, String name, String department) {
		this.id=id;
		this.name=name;
		this.department=department;
	}
	
	public void setId(String sid) {
		id=sid;
	}
	public void setName(String sName) {
		name=sName;
	}
	public void setDepartment(String dept) {
		department=dept;
	}
	
	public String getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getDepartment() {
		return department;
	}
	
	@Override
	public String toString() {
		return "Student ID: "+id+
				" Student Name: "+name+
				" Department: "+department;
	}
	

}

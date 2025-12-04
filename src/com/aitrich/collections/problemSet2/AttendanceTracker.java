package com.aitrich.collections.problemSet2;

import java.util.ArrayList;
import java.util.List;

public class AttendanceTracker {
	List<Student> studentsPresent=new ArrayList<>();
	
	public void markAttendance(Student student) {
		if(studentsPresent.contains(student)) { 
			System.out.println("Attendance has already been marked for this student");
		}else {
			studentsPresent.add(student);
			System.out.println("Attendance for "+student.getName()+" has been marked");
		}
		
	}
	
	public void isPresent(String stdId) {
		boolean found=false;
		 for(Student student: studentsPresent) {
			 if(student.getId().equals(stdId)) {
				 System.out.println("Student "+student.getName()+" with ID "+student.getId()+" is present.");
				 found=true;
				 break;
			 }
			
		 }
		 if(!found) {
			 System.out.println("The Student is Absent");

		 }
	}
	
	public int getTotalPresent() {
		return studentsPresent.size();
	}
	
	public void getAttendanceList() {
		for(Student student: studentsPresent) {
			System.out.println(student);
		}
	}
	
	

}

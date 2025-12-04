package com.aitrich.collections.problemSet2;

public class Main {
	public static void main(String[] args) {
		AttendanceTracker tracker=new AttendanceTracker();
		
		Student std1=new Student("S001","Aswin","JAVA");
		Student std2=new Student("S002","Abijith","JAVA");
		Student std3=new Student("S003","Naveen","JAVA");
		Student std4=new Student("S004","Benlin","JAVA");
		Student std5=new Student("S005","Akshay","JAVA");
		Student std6=new Student("S006","Edwin","DotNet");
		Student std7=new Student("S007","Vishnu","DotNet");

		
		tracker.studentsPresent.add(std1);
		tracker.studentsPresent.add(std2);
		tracker.studentsPresent.add(std3);
		tracker.studentsPresent.add(std4);
		tracker.studentsPresent.add(std5);
		
		tracker.getAttendanceList();
		
		System.out.println();
		tracker.isPresent("S001");
		System.out.println();

		tracker.markAttendance(std1);
		tracker.markAttendance(std6);
		tracker.markAttendance(std7);
		System.out.println();
		
		tracker.getAttendanceList();
		
		System.out.println();
		System.out.println("Total number of Students present: "+tracker.getTotalPresent());
		
		




	}

}

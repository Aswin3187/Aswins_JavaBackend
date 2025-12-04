package com.aitrich.collections.problemSet1;
import java.util.HashSet;
import java.util.TreeSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class HashSetTreeSet {
	static List<String>emailList=new ArrayList<>();
	
	public static void main(String[] args) {
		emailList.add("aswin3187@gmail.com");
		emailList.add("aswin3187@gmail.com");
		emailList.add("aswin3187@gmail.com");
		emailList.add("aswin3187@gmail.com");
		emailList.add("abijith@gmail.com");
		emailList.add("abijith@gmail.com");
		emailList.add("abijith@gmail.com");
		emailList.add("naveen@gmail.com");
		emailList.add("naveen@gmail.com");
		emailList.add("benlin@gmail.com");
		emailList.add("akshay@gmail.com");
		emailList.add("akshay@gmail.com");
		
		System.out.println("Email list containing duplicates");
		for(String mail:emailList) {
			System.out.println(mail);
		}

		System.out.println();
		System.out.println("Using HashSet: ");
		System.out.println(removeDuplicates(emailList));

		System.out.println("Using TreeSet: ");
		System.out.println(sortedEmails(emailList));
	

	}
	public static Set<String> removeDuplicates(List<String> emailList){
		Set<String>noDuplicates=new HashSet<>();
		noDuplicates.addAll(emailList);
		
		return noDuplicates;
	} 
	
	
	public static Set<String> sortedEmails(List<String>emailList){
		Set<String>sorted=new TreeSet<>();
		sorted.addAll(emailList);
		
		return sorted;
		
	}

}


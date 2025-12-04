package com.aitrich.collections.problemSet1;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
	static List<String>cart=new ArrayList<>();

	public static void main(String[] args) {
		addItem("Milk");
		addItem("Milk");
		addItem("Cheese");
		addItem("Paneer");
		
		removeItem("Cake");
		removeItem("Paneer");
		
		printCart();
		
	}
	
	public static void addItem(String item) {
		if(cart.contains(item)) {
			System.out.println(item+"  is already in your cart");
		}
		else {
			cart.add(item);
			System.out.println(item+"  added to cart!!");
		}
	}
	
	public static void removeItem(String itemName) {
		if(!cart.contains(itemName)) {
			System.out.println("There is no such item in cart");
		}
		else {
			cart.remove(itemName);
			System.out.println(itemName+" removed from cart!!");
		}
	}
	
	public static void printCart() {
		System.out.println("Items in cart:");
		for(String item:cart) {
			System.out.print(item+" ");
		}
	}

}

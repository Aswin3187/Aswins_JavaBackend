package com.aitrich.collections.problemSet1;

import java.util.ArrayList;
import java.util.List;

public class RestaurantOrderQueueSystem {
	static List<String>orders=new ArrayList<>();
	static int orderCount=0;
	
	public static void main(String[] args) {
		addOrder("4 Chappathi and 1 Butter Chicken");
		addOrder("1 Full Alfham Mandi");
		addOrder("3 Chicken Biriyani");
		addOrder("2 Beef Biriyani and 2Ltr Coke");
		addOrder("3 Masala Dosa");
		addOrder("4 Butter Naan and 1 Paneer Masala");
		System.out.println();
		
		addVIPOrder("5 Porotta and 2 Beef Roast",0);
		
		System.out.println();
		System.out.println("Before Processing Orders");
	
		viewAllOrders();
		
		System.out.println();
		System.out.println("Order of "+processNextOrder()+"  is being processed right now");
		System.out.println("Order of "+processNextOrder()+"  is being processed right now");

		System.out.println();
		System.out.println("After Processing Order");
		viewAllOrders();
		
		System.out.println();
		cancelOrder("3 Masala Dosa");
		System.out.println();
		System.out.println("After Cancellation of an order");
		viewAllOrders();
	}
	
	
	public static void addOrder(String orderDetails) {
		orders.add(orderCount, orderDetails);
		orderCount++;
		System.out.println("Order have been taken and order number is: "+orderCount);
	}
	
	public static String processNextOrder() {
		if(orders.isEmpty()) {
			return "No orders to process";
		}
		
		String nextOrder=orders.removeFirst();
		orderCount--;
		
		return nextOrder;
		
	}
	
	public static void addVIPOrder(String orderDetails, int position) {
		orders.add(position, orderDetails);
		orderCount++;
		System.out.println("VIP order has been taken and order Number is: "+(position+1));
	}
	
	public static void viewAllOrders() {
		for(String order:orders) {
			System.out.println(order);
		}
	}
	
	public static void cancelOrder(String orderDetails) {
		
		if(orders.isEmpty()) {
			System.out.println("There are no orders available to cancel");
		}
		
		if(orders.contains(orderDetails)) {
			orders.remove(orderDetails);
			orderCount--;
			System.out.println("The order of "+orderDetails+" has been cancelled");
			}
		else {
			System.out.println("There is no such order");
		}
	}

}

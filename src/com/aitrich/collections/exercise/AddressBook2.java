package com.aitrich.collections.exercise;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AddressBook2 {
	
	private List<Address> addressList=new ArrayList<>();
	
	
	public void addAddress(Address address) {
		if(addressList.contains(address)) {
			System.out.println("This address is already stored");
		}else {
			addressList.add(address);
		}
	}
	
	public void listByCountry() {
		Map<Country,List<Address>>countryMap=new HashMap<>();
		
		for(Address address:addressList) {
			Country country=address.getCountry();
			
			if(!countryMap.containsKey(country)) {
				countryMap.put(country, new ArrayList<Address>());
			}
			countryMap.get(country).add(address);
		}
			
			for(Country c:countryMap.keySet()) {
				System.out.println();
				System.out.println("Country: "+c.getName());
				System.out.println("------------------");
				
				List<Address>address=countryMap.get(c);
				
				for(Address a:address) {
					System.out.println(a);
				
				}
			}
		
	}

}

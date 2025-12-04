package com.aitrich.collections.exercise;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AddressBook {
	
	private List<Person> personList=new ArrayList<>();
	private List<Address> addressList=new ArrayList<>();
	
	public void addPerson(Person person) {
		if(personList.contains(person)) {
			System.out.println("This Person is already stored");
		}else {
			personList.add(person);
		}
	}
	
	public void displayPersonList() {
		for(Person person:personList) {
			System.out.println(person);
		}
	}
	
	public void addAddress(Address address) {
		if(addressList.contains(address)) {
			System.out.println("This address is already stored");
		}else {
			addressList.add(address);
		}
	}
	

	
	
	
	public void updateAddress(Person person, Address newAddress, String addressType ) {
		if(!personList.contains(person)) {
			System.out.println("No such person available");
			return;
		}
		
		if(addressType.equalsIgnoreCase("home")) {
			person.setHomeAddress(newAddress);
			
		}else if(addressType.equalsIgnoreCase("work")) {
			person.setWorkAddress(newAddress);
		}
		else {
			System.out.println("Wrong type");
		}
	}
		
		//listing by city
	
	public Map<City,List<Person>> groupByCity() {
		Map<City,List<Person>>cityMap=new HashMap<>();
		
		for(Person p:personList) {
			City city=p.getHomeAddress().getCity();
			
			if(!cityMap.containsKey(city)) {
				cityMap.put(city, new ArrayList<Person>());
			}
			cityMap.get(city).add(p);
		}
		
	
		return cityMap;
		
	}
	public void listByCity() {
		Map<City, List<Person>>cityMap=groupByCity();
		for(City city: cityMap.keySet()) {
			System.out.println();
			System.out.println("City: "+city.getName());
			System.out.println("------------------");
			
			List<Person>people=cityMap.get(city);
			
			for(Person p:people) {
				System.out.println(p.getFirstname());
				System.out.println(p.getHomeAddress());
			}
		}
	}
	
	//Listing by country
	
	public Map<Country,List<Person>> groupByCountry() {
		Map<Country,List<Person>>countryMap=new HashMap<>();
		
		for(Person p:personList) {
			Country country=p.getHomeAddress().getCountry();
			
			if(!countryMap.containsKey(country)) {
				countryMap.put(country, new ArrayList<Person>());
			}
			countryMap.get(country).add(p);
		}
		return countryMap;
		
	}
	
	public void listByCountry() {
		 Map<Country, List<Person>>countryMap=groupByCountry();
			for(Country c:countryMap.keySet()) {
				System.out.println();
				System.out.println("Country: "+c.getName());
				System.out.println("------------------");
				
				List<Person>people=countryMap.get(c);
				
				for(Person person:people) {
					System.out.println(person.getFirstname());
					System.out.println(person.getHomeAddress());
				}
			}
	}
	
	public int calculateAge(String dob) {
		String[]date=dob.split("-");
		int yearOfBirth=Integer.parseInt(date[2]);
		int currentYear=2025;
		int currentAge=currentYear-yearOfBirth;
		
		return currentAge;
	}
	
	public List<Person> checkAge() {
		List<Person>result=new ArrayList<>();
		
		
		for(Person person: personList) {
			int	currentAge=calculateAge(person.getDateOfBirth());
			
			if(currentAge>25) {
				result.add(person);
			}
			
		}
		return result;
	}
	
	public List<Person>personInCity(String cityName){
		List<Person>result=new ArrayList<>();
		for(Person person:personList) {
			String personCity=person.getWorkAddress().getCity().getName();
			if(personCity.equalsIgnoreCase(cityName)) {
				result.add(person);
			}
			
		}
		return result;
	}
	
	public List<Person>personInCityByAge(String cityName){
		List<Person>result=new ArrayList<>();
		int currentYear=2025;
		for(Person person:personList) {
			String[]date=person.getDateOfBirth().split("-");
			int yearOfBirth=Integer.parseInt(date[2]);
			int currentAge=currentYear-yearOfBirth;
			
			String city=person.getWorkAddress().getCity().getName();
			
			if(city.equalsIgnoreCase(cityName) && currentAge<20) {
				result.add(person);
			}
		}
		return result;
	}
	
	
	public Map<Country,List<Person>>groupByCountryThenCity(){
		Map<Country,List<Person>> countryMap=groupByCountry();
		
		for(Country country: countryMap.keySet()) {
			List<Person>people=countryMap.get(country);
			
			people.sort(new Comparator<Person>() {
				@Override
				public int compare(Person p1,Person p2) {
					return p1.getHomeAddress().getCity().getName().compareToIgnoreCase(p2.getHomeAddress().getCity().getName());
				}
			});
		}
		
		return countryMap;
	}
	
	public Map<Country,List<Person>>groupByCountryCityFirstName(){
		Map<Country,List<Person>>countryMap=groupByCountryThenCity();
		
		for(Country country:countryMap.keySet()) {
			List<Person>people=countryMap.get(country);
			
			people.sort(new Comparator<Person>() {
				
				@Override
				public int compare(Person p1,Person p2) {
					return p1.getFirstname().compareToIgnoreCase(p2.getFirstname());
				}
			});
		}
		
		return countryMap;
	}
	
	public Map<Country, List<Person>>groupByCityAge(){
		Map<Country,List<Person>>ageMap=groupByCountryThenCity();
		
		for(Country country:ageMap.keySet()) {
			List<Person>people=ageMap.get(country);
			
			people.sort(new Comparator<Person>() {
				@Override
				public int compare(Person p1,Person p2) {
					int age1=calculateAge(p1.getDateOfBirth());
					int age2=calculateAge(p2.getDateOfBirth());
					
					return Integer.compare(age2, age1);
				}
			});
		}
		
		return ageMap;
	}

}

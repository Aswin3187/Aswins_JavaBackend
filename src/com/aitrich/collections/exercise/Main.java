package com.aitrich.collections.exercise;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        AddressBook addBook = new AddressBook();
        AddressBook2 addBook2 = new AddressBook2();
        AddressBook3 addBook3 = new AddressBook3();

        // ==== COUNTRIES ====
        Country country1 = new Country(101, "India");
        Country country2 = new Country(102, "USA");
        Country country3 = new Country(103, "Canada");
        Country country4 = new Country(104, "Australia");
        Country country5 = new Country(105, "United Kingdom");
        Country country6 = new Country(106, "Germany");
        Country country7 = new Country(107, "France");
        Country country8 = new Country(108, "Italy");
        Country country9 = new Country(109, "Japan");
        Country country10 = new Country(110, "Brazil");
        Country country11 = new Country(111, "South Africa");
        Country country12 = new Country(112, "Singapore");

        // ==== CITIES ====
        City city1 = new City(1, "Palakkad", country1);
        City city2 = new City(2, "Thrissur", country1);
        City city3 = new City(3, "Kochi", country1);
        City city4 = new City(4, "Chennai", country1);

        City city5 = new City(5, "New York", country2);
        City city6 = new City(6, "Los Angeles", country2);

        City city7 = new City(7, "Toronto", country3);
        City city8 = new City(8, "Vancouver", country3);

        City city9 = new City(9, "Sydney", country4);
        City city10 = new City(10, "Melbourne", country4);

        City city11 = new City(11, "London", country5);
        City city12 = new City(12, "Manchester", country5);

        // ==== HOME ADDRESSES (Corrected) ====
        Address homeAddr1 = new Address(201, "Lotus Villa", "Flower Road", city1, country1, "9876543201", "home1@mail.com");
        Address homeAddr2 = new Address(202, "Green Heights", "Market Street", city2, country1, "9876543202", "home2@mail.com");
        Address homeAddr3 = new Address(203, "River Residency", "MG Road", city3, country1, "9876543203", "home3@mail.com");
        Address homeAddr4 = new Address(204, "Sunshine Apartments", "Beach Road", city4, country1, "9876543204", "home4@mail.com");

        Address homeAddr5 = new Address(205, "Hill View Towers", "Garden Street", city5, country2, "9876543205", "home5@mail.com");

        Address homeAddr6 = new Address(301, "Skyline Tower", "5th Avenue", city6, country2, "9123456701", "home6@mail.com");
        Address homeAddr7 = new Address(302, "Ocean View", "Sunset Blvd", city7, country3, "9123456702", "home7@mail.com");
        Address homeAddr8 = new Address(303, "Lake Apartments", "Michigan Ave", city8, country3, "9123456703", "home8@mail.com");
        Address homeAddr9 = new Address(304, "Pine Residency", "Woodland Road", city9, country4, "9123456704", "home9@mail.com");
        Address homeAddr10 = new Address(305, "Golden Gate Homes", "Lombard Street", city10, country4, "9123456705", "home10@mail.com");

        // ==== WORK ADDRESSES (Corrected) ====
        Address workAddr1 = new Address(401, "Tech Park", "IT Lane", city1, country1, "8000000001", "work1@mail.com");
        Address workAddr2 = new Address(402, "Business Center", "Corporate Road", city2, country1, "8000000002", "work2@mail.com");
        Address workAddr3 = new Address(403, "Metro Plaza", "Central Road", city3, country1, "8000000003", "work3@mail.com");
        Address workAddr4 = new Address(404, "City Tower", "Main Avenue", city4, country1, "8000000004", "work4@mail.com");

        Address workAddr5 = new Address(405, "Infotech Hub", "Tech Street", city5, country2, "8000000005", "work5@mail.com");

        Address workAddr6 = new Address(501, "Empire State Offices", "Broadway", city6, country2, "8111111101", "work6@mail.com");
        Address workAddr7 = new Address(502, "Hollywood Plaza", "Vine Street", city7, country3, "8111111102", "work7@mail.com");
        Address workAddr8 = new Address(503, "Windy Tower", "North Street", city8, country3, "8111111103", "work8@mail.com");
        Address workAddr9 = new Address(504, "Lone Star Offices", "Energy Avenue", city9, country4, "8111111104", "work9@mail.com");
        Address workAddr10 = new Address(505, "Golden Gate Plaza", "Market Street", city10, country4, "8111111105", "work10@mail.com");

        // ==== PERSONS ====
        Person p1 = new Person("Aswin", "S", "13-03-2003", homeAddr1, workAddr1);
        Person p2 = new Person("Abijith", "K", "01-05-2004", homeAddr2, workAddr2);
        Person p3 = new Person("Rahul", "M", "21-11-1998", homeAddr3, workAddr3);
        Person p4 = new Person("Devika", "Pr", "09-07-2000", homeAddr4, workAddr4);
        Person p5 = new Person("Sneha", "R", "19-02-1997", homeAddr5, workAddr5);

        Person p6 = new Person("John", "Walker", "28-09-1995", homeAddr6, workAddr6);
        Person p7 = new Person("John", "Stone", "16-04-2001", homeAddr7, workAddr7);
        Person p8 = new Person("Michael", "Smith", "30-01-1999", homeAddr8, workAddr8);
        Person p9 = new Person("Sophia", "Allen", "12-12-2002", homeAddr9, workAddr9);
        Person p10 = new Person("Daniel", "White", "03-03-2000", homeAddr10, workAddr10);

        Person p11 = new Person("Kiran", "Jose", "05-08-1996", homeAddr1, workAddr2);
        Person p12 = new Person("Arjun", "Raj", "14-06-1999", homeAddr2, workAddr3);
        Person p13 = new Person("Meera", "S", "27-10-2001", homeAddr3, workAddr4);
        Person p14 = new Person("Joseph", "Mathew", "22-02-1998", homeAddr4, workAddr5);
        Person p15 = new Person("Anjali", "Varma", "18-11-2003", homeAddr5, workAddr1);

        Person p16 = new Person("Oliver", "Brown", "09-09-2000", homeAddr6, workAddr7);
        Person p17 = new Person("Ava", "Taylor", "23-04-1997", homeAddr7, workAddr8);
        Person p18 = new Person("James", "Davis", "10-01-1996", homeAddr8, workAddr9);
        Person p19 = new Person("Mia", "Miller", "11-06-2002", homeAddr9, workAddr10);
        Person p20 = new Person("Ethan", "Wilson", "31-12-1995", homeAddr10, workAddr6);

        Person p21 = new Person("Sanjay", "P", "17-08-2004", homeAddr1, workAddr3);
        Person p22 = new Person("Riya", "Menon", "07-01-2005", homeAddr2, workAddr4);
        Person p23 = new Person("Vishnu", "N", "25-05-2003", homeAddr3, workAddr5);
        Person p24 = new Person("Lakshmi", "Kr", "02-02-1999", homeAddr4, workAddr1);
        Person p25 = new Person("Harish", "R", "30-07-1997", homeAddr5, workAddr2);

        // ==== ADD TO ADDRESSBOOK ====
        addBook.addPerson(p1); addBook.addPerson(p2); addBook.addPerson(p3); addBook.addPerson(p4); addBook.addPerson(p5);
        addBook.addPerson(p6); addBook.addPerson(p7); addBook.addPerson(p8); addBook.addPerson(p9); addBook.addPerson(p10);
        addBook.addPerson(p11); addBook.addPerson(p12); addBook.addPerson(p13); addBook.addPerson(p14); addBook.addPerson(p15);
        addBook.addPerson(p16); addBook.addPerson(p17); addBook.addPerson(p18); addBook.addPerson(p19); addBook.addPerson(p20);
        addBook.addPerson(p21); addBook.addPerson(p22); addBook.addPerson(p23); addBook.addPerson(p24); addBook.addPerson(p25);

        // ==== DISPLAY ====
        addBook.displayPersonList();
        System.out.println();

        addBook.listByCity();
        System.out.println();

        addBook.listByCountry();
        System.out.println();

        System.out.println(addBook.checkAge());
        System.out.println();

        // People working in city
        List<Person> workers = addBook.personInCity("Thrissur");
        for (Person p : workers) System.out.println(p.getFirstname());

        // AddressBook2 test
        addBook2.addAddress(homeAddr1);
        addBook2.addAddress(workAddr1);
        addBook2.listByCountry();

        System.out.println();

        // AddressBook3 test
        addBook3.addPerson(p1);
        addBook3.addPerson(p6);
        addBook3.addPerson(p7);
        addBook3.addPerson(new Person("Aswin", "S", "13-03-2003", homeAddr1, workAddr1));

        System.out.println();

        // Group by Country → City
        Map<Country, List<Person>> testMap = addBook.groupByCountryThenCity();
        System.out.println("\n=== TEST: Country-wise → City-wise Ordered Listing ===");

        for (Country country : testMap.keySet()) {
            System.out.println("\nCountry: " + country.getName());
            System.out.println("-------------------------------------");

            List<Person> people = testMap.get(country);
            for (Person p : people) {
                System.out.println(p.getFirstname() + " - " + p.getHomeAddress().getCity().getName());
            }
        }
        System.out.println();
        System.out.println("City then Firstname Sorting");
        System.out.println("-------------------");
        Map<Country,List<Person>> map = addBook.groupByCountryCityFirstName();

        for (Country c : map.keySet()) {
            System.out.println("\nCountry: " + c.getName());
            System.out.println("------------------------------------");

            for (Person p : map.get(c)) {
                System.out.println(p.getFirstname() + " - " +
                                   p.getHomeAddress().getCity().getName());
            }
        }

    }
}

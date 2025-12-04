package com.aitrich.collections.exercise;

import java.util.*;

public class AddressBook3 {

    private Set<Person> personSet = new HashSet<>();

    public void addPerson(Person person) {
        if (personSet.add(person)) {
            System.out.println("Successfully added");
        } else {
            System.out.println("Not added");
        }
    }

    
    private int calculateAge(String dob) {
        int currentYear = 2025;
        String[] parts = dob.split("-");
        int year = Integer.parseInt(parts[2]);
        return currentYear - year;
    }

    
    public Map<Country, List<Person>> listByAge() {

        Map<Country, List<Person>> ageMap = new HashMap<>();

        // Group the persons from personSet
        for (Person p : personSet) {
            Country country = p.getHomeAddress().getCountry();

            ageMap.putIfAbsent(country, new ArrayList<Person>());
            ageMap.get(country).add(p);
        }

        // Sort each country group by age
        for (Country country : ageMap.keySet()) {

            List<Person> people = ageMap.get(country);

            people.sort(new Comparator<Person>() {
                @Override
                public int compare(Person p1, Person p2) {

                    int age1 = calculateAge(p1.getDateOfBirth());
                    int age2 = calculateAge(p2.getDateOfBirth());

                    return Integer.compare(age2, age1); // descending (older first)
                }
            });
        }

        return ageMap;
    }
}

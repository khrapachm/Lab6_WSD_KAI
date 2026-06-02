package com.mycompany.lab6_wsd;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

class Abonent {
    private String surname;
    private String address;

    public Abonent(String surname, String address) {
        this.surname = surname;
        this.address = address;
    }

    public String getSurname() {
        return surname;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return String.format("Surname: %-10s | Address: %s", surname, address);
    }
}

public class Lab6_WSD {

    public static void main(String[] args) {
        TreeMap<Integer, Abonent> directory = new TreeMap<>();
        directory.put(555102, new Abonent("Smith", "123 Main Street"));
        directory.put(555999, new Abonent("Johnson", "456 Oak Avenue"));
        directory.put(555404, new Abonent("Smith", "101 Maple Drive"));
        directory.put(555200, new Abonent("Brown", "789 Pine Road"));
        directory.put(555777, new Abonent("Davis", "321 Elm Street"));

        System.out.println("----- Original list -----");
        for (Map.Entry<Integer, Abonent> entry : directory.entrySet()) {
            System.out.println("Phone: " + entry.getKey() + " -> " + entry.getValue().toString());
        }

        List<Map.Entry<Integer, Abonent>> listForSorting = new ArrayList<>(directory.entrySet());

        listForSorting.sort(new Comparator<Map.Entry<Integer, Abonent>>() {
            @Override
            public int compare(Map.Entry<Integer, Abonent> entry1, Map.Entry<Integer, Abonent> entry2) {
                Abonent abonent1 = entry1.getValue();
                Abonent abonent2 = entry2.getValue();

                int surnameComparison = abonent1.getSurname().compareTo(abonent2.getSurname());
                
                if (surnameComparison != 0) {
                    return surnameComparison;
                }
                
                return abonent1.getAddress().compareTo(abonent2.getAddress());
            }
        });

        System.out.println("\n----- List sorted by surname and by address ----");
        for (Map.Entry<Integer, Abonent> entry : listForSorting) {
            System.out.println("Phone: " + entry.getKey() + " -> " + entry.getValue().toString());
        }
        
        System.out.println("\n=== Application Finished ===");
    }
}
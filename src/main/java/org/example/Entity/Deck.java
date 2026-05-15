package org.example.Entity;

import java.util.HashMap;
import java.util.Map;

public class Deck {
    private String name;
    private String customerName;
    private Map<String, Integer> cards;

    public Deck(String name, String customerName){
        this.name = name;
        this.customerName = customerName;
        cards = new HashMap<>();
    }

    public Deck(String name, String customerName, Map<String, Integer> cards){
        this.name = name;
        this.customerName = customerName;
        this.cards = cards;
    }

    public String toCSV(){
        String products = "";
        for (Map.Entry<String, Integer> entry : cards.entrySet()){
            products += entry.getKey() + "-" + entry.getValue() + ";";
        }
        return name + "," + customerName + "," + products;
    }

    public String getName(){
        return name;
    }

    public void addToCards(String card, Integer value){
        cards.put(card, value);
    }
}

package org.example.Entity;

import java.util.HashMap;
import java.util.Map;

public class Bundle {
    private String name;

    private Map<String, Integer> cards;

    public Bundle(String name){
        this.name = name;
        this.cards = new HashMap<>();
    }

    public Bundle(String name, Map<String, Integer> cards){
        this.name = name;
        this.cards = cards;
    }

    public String toCSV(){
        String products = "";
        for (Map.Entry<String, Integer> entry : cards.entrySet()){
            products += entry.getKey() + "-" + entry.getValue() + ";";
        }
        return name + "," + products;
    }

    public String getName(){
        return name;
    }

    public void addToBundle(String product, Integer value){
        if (cards.containsKey(product)){
            cards.put(product, value + cards.get(product));
            return;
        }
        cards.put(product, value);
    }

    public void removeFromBundle(String product, Integer value){
        if (cards.containsKey(product)){
            cards.put(product, cards.get(product) - value);
        }
    }

    public void removeAllFromBundle(){
        cards.clear();
    }

    public Map<String, Integer> getCards(){
        return cards;
    }
}

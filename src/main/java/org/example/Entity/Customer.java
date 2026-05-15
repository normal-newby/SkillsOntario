package org.example.Entity;

import org.example.CsvDatabase;

import java.util.HashMap;
import java.util.Map;

public class Customer {
    private String name;

    Map<String, Product> inventory;

    public Customer(String name, Map<String, Product> inventory){
        this.name = name;
        this.inventory = inventory;
    }
    public Customer(String name){
        this.name = name;
        this.inventory = new HashMap<>();
    }

    public String toCSV(){
        String products = "";
        for (Map.Entry<String, Product> entry : inventory.entrySet()){
            Product product = entry.getValue();
            products += entry.getKey() + "-" + product.getName() + "-" + product.getValue() + ";";
        }
        return  name + "," + products;
    }

    public String getName(){
        return name;
    }

    public void addToInventory(String type, String product, Integer value){
        if (inventory.containsKey(new Product(product, value))){
            inventory.put(type, new Product(
                    product,
                    inventory.get(product).getValue() + value
            ));
            return;
        }
        inventory.put(type, new Product(product, value)
        );
    }

    public void removeFromInventory(String type, String product, Integer value){
        if (inventory.containsKey(new Product(product, value))) {
            inventory.put(type, new Product(product, inventory.get(product).getValue() - value));
        }
    }

    public void removeAllFromInventory(){
        inventory.clear();
    }

    public Map<String, Product> getInventory(){
        return inventory;
    }
}

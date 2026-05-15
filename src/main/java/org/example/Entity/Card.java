package org.example.Entity;

public class Card {
    private String name;
    private String element;
    private String rarity;
    private Integer price;
    private Integer stock;

    public Card(String name, String element, String rarity, Integer price, Integer stock){
        this.name = name;
        this.element = element;
        this.rarity = rarity;
        this.price = price;
        this.stock = stock;
    }

    public String toCSV(){
        return name + ',' + element + ',' + rarity + ',' + price + ',' + stock;
    }

    public String getName(){
        return name;
    }

    public String getElement(){
        return element;
    }

    public String getRarity() {
        return rarity;
    }

    public Integer getPrice() {
        return price;
    }

    public Integer getStock(){
        return stock;
    }

    public void setElement(String element){
        this.element = element;
    }

    public void setRarity(String rarity){
        this.rarity = rarity;
    }

    public void setPrice(Integer price){
        this.price = price;
    }

    public void setStock(Integer stock){
        this.stock = stock;
    }
}

package org.example.Repository;

import org.example.CsvDatabase;
import org.example.Entity.Card;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CardRepository {
    private CsvDatabase csvDatabase;

    private static final String NAME = "card";
    private static final String HEADER = "NAME,ELEMENT,RARITY,PRICE,STOCK";

    public CardRepository(){
        this.csvDatabase = new CsvDatabase(NAME, HEADER);
    }

    public List<Card> readCards() throws IOException {
        List<String[]> data = csvDatabase.readAll();
        List<Card> cards = new ArrayList<>();
        for (String[] card : data){
            cards.add(new Card(
                    card[0],
                    card[1],
                    card[2],
                    Integer.parseInt(card[3]),
                    Integer.parseInt(card[4])
            ));
        }
        return cards;
    }

    public void writeCards(List<Card> cards) throws IOException {
        List<String> items = new ArrayList<>();
        for (Card card : cards){
            items.add(card.toCSV());
        }

        csvDatabase.writeAll(items);
    }

    public static Card findCardByName(List<Card> cards, String name){
        return cards.stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public void addCard(String name, String rarity, String element, String price, String stock) throws IOException {
        List<Card> cards = readCards();

        if (findCardByName(cards, name) != null){
            System.out.println("card already exists!");
            return;
        }

        cards.add(new Card(
                name,
                rarity,
                element,
                Integer.parseInt(price),
                Integer.parseInt(stock)
        ));

        writeCards(cards);

        System.out.println("Card " + name + " added!");
    }

    public void updateCard(String name, String field, String value) throws IOException {
        List<Card> cards = readCards();
        Card card = findCardByName(cards, name);

        if (card == null){
            System.out.println("Card does not exist");
            return;
        }

        if (field.equalsIgnoreCase("element")){
            card.setElement(value);
        } else if (field.equalsIgnoreCase("rarity")){
            card.setRarity(value);
        } else if (field.equalsIgnoreCase("price")) {
            card.setPrice(Integer.parseInt(value));
        } else if (field.equalsIgnoreCase("stock")){
            card.setStock(Integer.parseInt(value));
        } else {
            System.out.println("Field does not exist");
            return;
        }

        System.out.println("Card updated!");
        writeCards(cards);
    }

    public void deleteCard(String name) throws IOException {
        List<Card> cards = readCards();
        Card card = findCardByName(cards, name);

        if (card == null){
            System.out.println("Card does not exist");
            return;
        }

        cards.remove(card);

        System.out.println("Card deleted!");
    }

    public void showAllCards() throws IOException {
        List<Card> cards = readCards();
        if (cards.isEmpty()){
            System.out.println("No cards available");
            return;
        }
        for (Card card : cards){
            System.out.println(card.getName() + " " + card.getStock());
        }
    }
}

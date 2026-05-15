package org.example.Repository;

import org.example.CsvDatabase;
import org.example.Entity.Bundle;
import org.example.Entity.Deck;
import org.example.Menu;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DeckRepository {
    private CsvDatabase csvDatabase;

    private static final String NAME = "deck";
    private static final String HEADER = "NAME,CUSTOMER_NAME,ITEMS";

    public DeckRepository(){
        this.csvDatabase = new CsvDatabase(NAME, HEADER);
    }

    public List<Deck> readDeck() throws IOException {
        List<String[]> data = csvDatabase.readAll();
        List<Deck> decks = new ArrayList<>();
        for (String[] deck : data){
            String name = deck[0];
            String customerName = deck[1];
            if (deck.length == 2) {
                decks.add(new Deck(name, customerName));
                continue;
            }
            String[] items = deck[2].split(";");
            HashMap<String, Integer> inventory = new HashMap<>();
            for (String item : items){
                String[] productValue = item.split("-");
                inventory.put(productValue[0], Integer.parseInt(productValue[1]));
            }
            decks.add(new Deck(
                    name, customerName, inventory
            ));
        }
        return decks;
    }

    private void writeDecks(List<Deck> decks) throws IOException {
        List<String> items = new ArrayList<>();
        for (Deck deck : decks){
            items.add(deck.toCSV());
        }

        csvDatabase.writeAll(items);
    }

    public static Deck findByDeckName(List<Deck> decks, String name){
        return decks.stream()
                .filter(b -> b.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public void updateDeck(String quantity, String card, String name, String customerName) throws IOException {
        List<Deck> decks = readDeck();
        Deck deck = findByDeckName(decks, name);

    }
}

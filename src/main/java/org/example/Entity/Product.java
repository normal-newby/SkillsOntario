package org.example.Entity;

import org.example.Repository.BundleRepository;
import org.example.Repository.CardRepository;
import org.example.Repository.CustomerRepository;

import java.io.IOException;
import java.util.List;

public class Product {
    private String name;
    private Integer value;

    private static CardRepository cardRepository = new CardRepository();
    private static BundleRepository bundleRepository = new BundleRepository();

    public Product(String name, Integer value){
        this.name = name;
        this.value = value;
    }

    public String getName(){
        return name;
    }

    public Integer getValue(){
        return value;
    }

    public static String getType(String name) throws IOException {
        List<Card> cards = cardRepository.readCards();
        Card card = CardRepository.findCardByName(cards, name);
        if (card != null){
            return "card";
        }
        List<Bundle> bundles = bundleRepository.readBundle();
        Bundle bundle = BundleRepository.findByBundleName(bundles, name);
        if (bundle != null){
            return "bundle";
        }
        return null;
    }
}

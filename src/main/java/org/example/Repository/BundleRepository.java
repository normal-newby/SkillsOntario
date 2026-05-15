package org.example.Repository;

import org.example.CsvDatabase;
import org.example.Entity.Bundle;
import org.example.Entity.Customer;
import org.example.Menu;

import java.io.IOException;
import java.util.*;

public class BundleRepository {
    private CsvDatabase csvDatabase;

    private static final String NAME = "bundle";
    private static final String HEADER = "NAME,ITEMS";

    public BundleRepository(){
        this.csvDatabase = new CsvDatabase(NAME, HEADER);
    }

    public List<Bundle> readBundle() throws IOException {
        List<String[]> data = csvDatabase.readAll();
        List<Bundle> bundles = new ArrayList<>();
        for (String[] bundle : data){
            String name = bundle[0];
            if (bundle.length == 1) {
                bundles.add(new Bundle(name));
                continue;
            }
            String[] items = bundle[1].split(";");
            HashMap<String, Integer> inventory = new HashMap<>();
            for (String item : items){
                String[] productValue = item.split("-");
                inventory.put(productValue[0], Integer.parseInt(productValue[1]));
            }
            bundles.add(new Bundle(
                    name, inventory
            ));
        }
        return bundles;
    }

    private void writeBundles(List<Bundle> bundles) throws IOException {
        List<String> items = new ArrayList<>();
        for (Bundle bundle : bundles){
            items.add(bundle.toCSV());
        }

        csvDatabase.writeAll(items);
    }

    public static Bundle findByBundleName(List<Bundle> bundles, String name){
        return bundles.stream()
                .filter(b -> b.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public void addBundle(String name, List<String> input) throws IOException {
        changeBundle(name, input, "add");
    }

    public void removeBundle(String name, List<String> input) throws IOException {
        changeBundle(name, input, "remove");
    }

    public void changeBundle(String name, List<String> input, String action) throws IOException {
        List<String> commands = Menu.getCommands(input);

        if (commands.size() % 2 != 0){
            System.out.println("Invalid structure");
            return;
        }

        List<Bundle> bundles = readBundle();
        Bundle bundle = findByBundleName(bundles, name);
        if (bundle == null && action.equalsIgnoreCase("remove")){
            System.out.println("Bundle does not exist");
            return;
        } else if (bundle == null && action.equalsIgnoreCase("add")){
            Map<String, Integer> newCards = new HashMap<>();
            Integer quantity;
            String product;
            for (int i = 0; i < commands.size(); i += 2){
                quantity = Integer.parseInt(commands.get(i));
                product = commands.get(i+1);
                newCards.put(product, quantity);
            }
            bundles.add(new Bundle(
                    name, newCards
            ));

            writeBundles(bundles);

            System.out.println("New bundle " + name + " created!");
            return;
        }

        Integer quantity;
        String product;
        for (int i = 0; i < commands.size(); i+=2){
            quantity = Integer.parseInt(commands.get(i));
            product = commands.get(i+1);
            if (action.equalsIgnoreCase("add")) {
                bundle.addToBundle(product, quantity);
            } else if (action.equalsIgnoreCase("remove")) {
                bundle.removeFromBundle(product,quantity);
            }
        }

        writeBundles(bundles);

        System.out.println("Bundle changed");
    }

    public void clearBundle(String name) throws IOException {
        List<Bundle> bundles = readBundle();
        Bundle bundle = findByBundleName(bundles, name);
        if (bundle == null){
            System.out.println("Bundle does not exist");
            return;
        }
        bundle.removeAllFromBundle();

        writeBundles(bundles);

        System.out.println("Removed bundle " + name + " from bundles");
    }

    public void deleteBundle(String name) throws IOException {
        List<Bundle> bundles = readBundle();
        Bundle bundle = findByBundleName(bundles, name);
        if (bundle == null){
            System.out.println("Bundle does not exist");
            return;
        }

        bundles.remove(bundle);

        writeBundles(bundles);

        System.out.println("Deleted bundle " + bundle);
    }
}

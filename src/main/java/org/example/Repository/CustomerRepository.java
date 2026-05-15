package org.example.Repository;

import org.example.CsvDatabase;
import org.example.Entity.Bundle;
import org.example.Entity.Card;
import org.example.Entity.Customer;
import org.example.Entity.Product;
import org.example.Menu;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class CustomerRepository {
    private CsvDatabase csvDatabase;
    private CardRepository cardRepository;
    private BundleRepository bundleRepository;

    private static final String NAME = "customer";
    private static final String HEADER = "NAME,ITEMS(TYPE-NAME-AMOUNT)";

    public CustomerRepository(){
        this.csvDatabase = new CsvDatabase(NAME, HEADER);
        this.cardRepository = new CardRepository();
        this.bundleRepository = new BundleRepository();
    }

    private List<Customer> readCustomers() throws IOException {
        List<String[]> data = csvDatabase.readAll();
        List<Customer> customers = new ArrayList<>();
        for (String[] customer : data){
            String name = customer[0];
            if (customer.length == 1) {
                customers.add(new Customer(name));
                continue;
            }
            String[] items = customer[1].split(";");
            HashMap<String, Product> inventory = new HashMap<>();
            for (String item : items){
                String[] product = item.split("-");
                inventory.put(product[0], new Product(
                        product[1],
                        Integer.parseInt(product[2])
                ));
            }
            customers.add(new Customer(
                    name, inventory
            ));
        }
        return customers;
    }

    private void writeCustomers(List<Customer> customers) throws IOException {
        List<String> items = new ArrayList<>();
        for (Customer customer : customers){
            items.add(customer.toCSV());
        }

        csvDatabase.writeAll(items);
    }

    public Customer findByCustomerName(List<Customer> customers, String name){
        return customers.stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public void addCustomer(String name) throws IOException {
        List<Customer> customers = readCustomers();

        customers.add(new Customer(name));

        writeCustomers(customers);

        System.out.println("Customer added!");
    }

    public void deleteCustomer(String name) throws IOException {
        List<Customer> customers = readCustomers();

        Customer customer = findByCustomerName(customers, name);

        if (customer == null){
            System.out.println("Customer does not exist");
            return;
        }

        customers.remove(customer);

        writeCustomers(customers);

        System.out.println("Removed customer " + name);
    }

    public void removeAll(String name) throws IOException {
        List<Customer> customers = readCustomers();
        Customer customer = findByCustomerName(customers, name);
        if (customer == null){
            System.out.println("Customer does not exist");
            return;
        }
        customer.removeAllFromInventory();

        writeCustomers(customers);

        System.out.println("Removed all from customer cart " + name);
    }

    public void addProducts(String name, List<String> input) throws IOException {
        changeProducts(name, input, "add");
    }

    public void removeProducts(String name, List<String> input) throws IOException{
        changeProducts(name, input, "remove");
    }

    private void changeProducts(String name, List<String> input, String action) throws IOException {
        List<String> commands = Menu.getCommands(input);

        if (commands.size() % 2 != 0){
            System.out.println("Invalid structure");
            return;
        }

        List<Customer> customers = readCustomers();
        Customer customer = findByCustomerName(customers, name);
        if (customer == null){
            System.out.println("Customer does not exist");
            return;
        }

        System.out.println(customer);

        Integer quantity;
        String product;
        String type;
        for (int i = 0; i < commands.size(); i+=2){
            quantity = Integer.parseInt(commands.get(i));
            product = commands.get(i+1);
            type = Product.getType(product);
            if (type == null){
                System.out.println("Product does not exist anywhere");
                return;
            }
            if (action.equalsIgnoreCase("add")) {
                customer.addToInventory(type, product, quantity);
            } else if (action.equalsIgnoreCase("remove")){
                customer.removeFromInventory(type, product, quantity);
            }
        }

        writeCustomers(customers);

        System.out.println("Changed cart");
    }

    public void checkOut(String name) throws IOException {
        List<Customer> customers = readCustomers();

        Customer customer = findByCustomerName(customers, name);
        if (customer == null){
            System.out.println("Customer does not exist");
            return;
        }

        Map<String, Product> cart = customer.getInventory();

        List<Card> cards = cardRepository.readCards();

        int price = 0;

        for (Map.Entry<String, Product> entry : cart.entrySet()){ // Filter all to cards (decompose bundle)
            String type = entry.getKey();
            Product product = entry.getValue();
            String productName = product.getName();
            Integer productValue = product.getValue();

            if (type.equalsIgnoreCase("card")){
                Card card = CardRepository.findCardByName(cards, productName);
                card.setStock(card.getStock() - productValue);
                price += productValue * card.getPrice();
            } else if (type.equalsIgnoreCase("bundle")){
                Bundle bundle = BundleRepository.findByBundleName(bundleRepository.readBundle(), productName);
                for (Map.Entry<String, Integer> bundleEntry : bundle.getCards().entrySet()){
                    Card card = CardRepository.findCardByName(cards, bundleEntry.getKey());
                    card.setStock(card.getStock() - productValue);
                    price += productValue * card.getPrice() * bundleEntry.getValue();
                }
            }
        }

        cardRepository.writeCards(cards);
        customer.removeAllFromInventory();

        writeCustomers(customers);

        System.out.println(name + " $" + price);
    }
}

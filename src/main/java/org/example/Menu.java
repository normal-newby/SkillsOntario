package org.example;

import org.example.Entity.Deck;
import org.example.Repository.BundleRepository;
import org.example.Repository.CardRepository;
import org.example.Repository.CustomerRepository;
import org.example.Repository.DeckRepository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Menu {
    private final Scanner sc = new Scanner(System.in);

    private CardRepository cardRepository;
    private CustomerRepository customerRepository;
    private BundleRepository bundleRepository;
    private DeckRepository deckRepository;

    public Menu(){
        this.cardRepository = new CardRepository();
        this.customerRepository = new CustomerRepository();
        this.bundleRepository = new BundleRepository();
        this.deckRepository = new DeckRepository();
    }

    public void run() throws IOException {
        while (true){
            System.out.print(">>> ");
            List<String> input = getInput();
            if (input == null){
                return;
            }
            String start = input.get(0);
            if (start.equalsIgnoreCase("card")){
                handleCard(input);
            } else if (start.equalsIgnoreCase("report")){
                if (!input.get(1).equalsIgnoreCase("inventory")){
                    System.out.println("Not a valid command");
                    continue;
                }
                cardRepository.showAllCards();
            } else if (start.equalsIgnoreCase("customer")){
                handleCustomer(input);
            } else if (start.equalsIgnoreCase("cart")){
                handleCart(input);
            } else if (start.equalsIgnoreCase("checkout")) {
                if (input.size() != 2) {
                    System.out.println("Not a valid command");
                    continue;
                }
                customerRepository.checkOut(input.get(1));
            } else if (start.equalsIgnoreCase("bundle")) {
                handleBundle(input);
            } else if (start.equalsIgnoreCase("deck")) {

            } else {
                System.out.println("Not a valid command");
            }
        }
    }

    private void handleDeck(List<String> input) throws IOException {
        int sz = input.size();
        if (sz < 4){
            System.out.println("Not a valid command");
            return;
        }
        String command = input.get(3);
        String deckName = input.get(2);
        String name = input.get(1);

        if (command.equalsIgnoreCase("add")){
            deckRepository.updateDeck(input.get(4), input.get(5), name);
        }
    }

    private void handleBundle(List<String> input) throws IOException {
        int sz = input.size();
        if (sz < 3){
            System.out.println("Not a valid command");
            return;
        }
        String command = input.get(2);
        String name = input.get(1);

        if (command.equalsIgnoreCase("add")){
            bundleRepository.addBundle(name, input);
        } else if (command.equalsIgnoreCase("remove")){
            bundleRepository.removeBundle(name, input);
        } else if (command.equalsIgnoreCase("clear")){
            bundleRepository.clearBundle(name);
        } else if (command.equalsIgnoreCase("delete")){
            bundleRepository.deleteBundle(name);
        } else {
            System.out.println("Not a valid command");
        }
    }

    private void handleCart(List<String> input) throws IOException {
        int sz = input.size();
        if (sz < 3){
            System.out.println("Not a valid command");
            return;
        }
        String command = input.get(2);
        String name = input.get(1);

        if (command.equalsIgnoreCase("add")){
            customerRepository.addProducts(name, input);
        } else if (command.equalsIgnoreCase("remove")){
            customerRepository.removeProducts(name, input);
        } else if (command.equalsIgnoreCase("clear")){
            customerRepository.removeAll(name);
        } else {
            System.out.println("Not a valid command");
        }
    }

    private void handleCustomer(List<String> input) throws IOException {
        int sz = input.size();
        if (sz < 3){
            System.out.println("Not a valid command");
            return;
        }
        String command = input.get(2);
        String name = input.get(1);
        if (command.equalsIgnoreCase("create")){
            customerRepository.addCustomer(name);
        } else if (command.equalsIgnoreCase("delete")){
            customerRepository.deleteCustomer(name);
        } else {
            System.out.println("Not a valid command");
        }
    }

    private void handleCard(List<String> input) throws IOException {
        int sz = input.size();
        if (sz < 3){
            System.out.println("Not a valid command");
            return;
        }
        String command = input.get(2);
        String name = input.get(1);
        if (command.equalsIgnoreCase("create")){
            if (sz != 11){
                System.out.println("Not a valid command");
                return;
            }
            String element = input.get(4);
            String rarity = input.get(6);
            String price = input.get(8);
            String stock = input.get(10);
            cardRepository.addCard(name, element, rarity, price, stock);

        } else if (command.equalsIgnoreCase("update")){
            if (sz != 5){
                System.out.println("Not a valid command");
                return;
            }
            cardRepository.updateCard(name, input.get(3), input.get(4));
        } else if (command.equalsIgnoreCase("delete")){
            if (sz != 3){
                System.out.println("Not a valid command");
                return;
            }
            cardRepository.deleteCard(name);
        } else {
            System.out.println("Not a valid command");
        }

    }

    public static List<String> getCommands(List<String> input){
        return input.subList(3, input.size())
                .stream().filter(command -> !command.equalsIgnoreCase("and"))
                .collect(Collectors.toList());
    }

    private List<String> getInput() throws IOException{
        List<String> input = new ArrayList<>();
        while (true){
            String nxt = sc.next();
            if (nxt.isEmpty()) {
                return null;
            }

            if (nxt.charAt(nxt.length()-1) == ';'){
                input.add(nxt.substring(0, nxt.length()-1));
                break;
            } else {
                input.add(nxt);
            }
        }
        return input;
    }
}

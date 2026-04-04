package isp.lab6.exercise3;

import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private final OnlineStore store;
    private final Scanner scanner;

    public UserInterface(OnlineStore store) {
        this.store = store;
        this.scanner = new Scanner(System.in);
    }

    public void loadInterface() {
        boolean running = true;

        while (running) {
            System.out.println("\n=== Demo Online Shop ===");
            System.out.println("1. List products");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            String option = scanner.nextLine();
            switch (option) {
                case "1":
                    printProducts(store.getProducts());
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void printProducts(List<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i));
        }
    }
}

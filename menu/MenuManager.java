package menu;

import database.ClothingItemDAO;
import model.ClothingItem;
import model.Shirt;
import model.Jacket;
import java.util.List;
import java.util.Scanner;

public class MenuManager implements Menu {
    private final ClothingItemDAO dao = new ClothingItemDAO();
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void run() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- CLOTHING STORE MENU (DATABASE MODE) ---");
            System.out.println("1. Add Shirt");
            System.out.println("2. View All Items");
            System.out.println("3. Search by Name");
            System.out.println("4. Update Stock");
            System.out.println("5. Delete Item");
            System.out.println("6. Exit");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addShirt();
                case 2 -> viewAll();
                case 3 -> searchByName();
                case 4 -> updateStock();
                case 5 -> deleteItem();
                case 6 -> {
                    running = false;
                    System.out.println("Exiting program...");
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private void addShirt() {
        System.out.print("Brand: "); String brand = scanner.nextLine();
        System.out.print("Color: "); String color = scanner.nextLine();
        System.out.print("Price: "); double price = scanner.nextDouble();
        System.out.print("Stock: "); int stock = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Size (S/M/L/XL): "); String size = scanner.nextLine();

        ClothingItem shirt = new Shirt(brand, color, price, stock, size);
        dao.insertClothingItem(shirt);
        System.out.println("Shirt added to database!");
    }

    private void viewAll() {
        List<ClothingItem> items = dao.getAllItems();
        if (items.isEmpty()) {
            System.out.println("Database is empty.");
        } else {
            items.forEach(System.out::println);
        }
    }

    private void searchByName() {
        System.out.print("Enter brand to search: ");
        String name = scanner.nextLine();
        List<ClothingItem> results = dao.searchByName(name);
        results.forEach(System.out::println);
    }
    private void searchItems() {
        System.out.print("Enter brand name to search: ");
        String query = scanner.nextLine();

        List<ClothingItem> results = dao.searchByName(query);

        if (results.isEmpty()) {
            System.out.println("No items found matching: " + query);
        } else {
            System.out.println("\n--- Search Results ---");
            results.forEach(System.out::println);
        }
    }
    private void updateStock() {
        System.out.print("Enter ID of item to update: ");
        int id = scanner.nextInt();
        System.out.print("Enter new stock quantity: ");
        int newStock = scanner.nextInt();

        if (dao.updateStock(id, newStock)) {
            System.out.println("Stock updated successfully!");
        } else {
            System.out.println("Item not found.");
        }
    }

    private void deleteItem() {
        System.out.print("Enter ID to delete: ");
        int id = scanner.nextInt();
        System.out.print("Are you sure? (y/n): ");
        String confirm = scanner.next();

        if (confirm.equalsIgnoreCase("y")) {
            if (dao.deleteItem(id)) {
                System.out.println("Item deleted!");
            } else {
                System.out.println("Delete failed.");
            }
        }
    }
}
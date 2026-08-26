/*
 * COM1321  Object Oriented Programming
 * ASSIGNMENT 1
 * STUDENT: Thabo Louis Mojela
 * STUDENT NUMBER: 24030481
 * MAIN CLASS  ExtremeITProductsApp
Questions 1.1 – 1.10
 */

package extremeITproductApp;

import java.util.ArrayList;
import java.util.Scanner;

public class ExtremeITProductsApp {
    static ArrayList<Product> products = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        displayMenu(); // Q1.1 – start with menu
    }

   // Q1.1 – Display Menu
public static void displayMenu() {
    System.out.println("\nBRIGHT FUTURE TECHNOLOGIES APPLICATION");
    System.out.println("Enter (1) to launch menu or any other key to exit");

    int option;
    int startChoice = input.nextInt();   // prompt user to press 1
    input.nextLine();

    if (startChoice == 1) {
        do {
            System.out.println("\nEXTREME IT PRODUCTS APPLICATION");
            System.out.println("(1) Capture a new product");   // Q1.2 + Q1.4
            System.out.println("(2) Search for a product");   // Q1.5
            System.out.println("(3) Update a product");       // Q1.6 + Q1.9 + Q1.10
            System.out.println("(4) Delete a product");       // Q1.7 + Q1.9
            System.out.println("(5) Print report");           // Q1.8 + Q1.10
            System.out.println("(6) Exit Application");
            System.out.print("Enter your choice: ");

            option = input.nextInt();
            input.nextLine();

            switch (option) {
                case 1 -> captureProduct();
                case 2 -> searchProduct();
                case 3 -> updateProduct();
                case 4 -> deleteProduct();
                case 5 -> printReport();
                case 6 -> System.out.println("Exiting application...");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (option != 6);
    } else {
        System.out.println("Exiting application...");
    }
}


    // Q1.2 + Q1.4 – Capture Product
    public static void captureProduct() {
        System.out.print("Enter Product Code: ");
        String code = input.nextLine();
        System.out.print("Enter Product Name: ");
        String name = input.nextLine();

        String category = "";
        while (true) {
            System.out.println("Select Category:");
            System.out.println("1. Desktop Computer\n2. Laptop\n3. Tablet\n4. Printer\n5. Gaming Console");
            System.out.print("Enter choice (1–5): ");
            int choice = input.nextInt();
            input.nextLine();
            if (choice >= 1 && choice <= 5) {
                category = switch (choice) {
                    case 1 -> "Desktop Computer";
                    case 2 -> "Laptop";
                    case 3 -> "Tablet";
                    case 4 -> "Printer";
                    case 5 -> "Gaming Console";
                    default -> "Unknown";
                };
                break;
            } else System.out.println("Invalid selection. Try again.");
        }

        System.out.print("Enter Warranty (months): ");
        int warranty = input.nextInt();
        System.out.print("Enter Price (R): ");
        double price = input.nextDouble();
        System.out.print("Enter Stock Level: ");
        int stock = input.nextInt();
        input.nextLine();

        products.add(new Product(code, name, category, price, stock, warranty));
        System.out.println("Product captured successfully!");
    }

    // Q1.5 – Search Product
    public static void searchProduct() {
        System.out.print("Enter Product Code to search: ");
        String code = input.nextLine();
        for (Product p : products) {
            if (p.getCode().equalsIgnoreCase(code)) {
                System.out.println("Product found:\n" + p);
                return;
            }
        }
        System.out.println("Product not found.");
    }

    // Q1.6 + Q1.9 + Q1.10 – Update Product
    public static void updateProduct() {
        System.out.print("Enter Product Code to update: ");
        String code = input.nextLine();
        for (Product p : products) {
            if (p.getCode().equalsIgnoreCase(code)) {
                System.out.print("Update warranty? (y/n): ");
                if (input.nextLine().equalsIgnoreCase("y")) {
                    System.out.print("Enter new warranty (months): ");
                    p.setWarranty(input.nextInt());
                    input.nextLine();
                }
                System.out.print("Update price? (y/n): ");
                if (input.nextLine().equalsIgnoreCase("y")) {
                    System.out.print("Enter new price: ");
                    p.setPrice(input.nextDouble());
                    input.nextLine();
                }
                System.out.print("Update stock? (y/n): ");
                if (input.nextLine().equalsIgnoreCase("y")) {
                    System.out.print("Enter new stock level: ");
                    p.setStock(input.nextInt());
                    input.nextLine();
                }
                System.out.println("Product updated successfully!");
                return;
            }
        }
        System.out.println("Invalid Product – cannot be located.");
    }

    // Q1.7 + Q1.9 – Delete Product
    public static void deleteProduct() {
        System.out.print("Enter Product Code to delete: ");
        String code = input.nextLine();
        for (Product p : products) {
            if (p.getCode().equalsIgnoreCase(code)) {
                System.out.print("Confirm delete? (y/n): ");
                if (input.nextLine().equalsIgnoreCase("y")) {
                    products.remove(p);
                    System.out.println("Product deleted successfully!");
                } else System.out.println("Deletion cancelled.");
                return;
            }
        }
        System.out.println("Invalid Product – cannot be located.");
    }

    // Q1.8 + Q1.10 – Print Report
    public static void printReport() {
        System.out.println("\nPRODUCT REPORT");
        for (Product p : products) {
            System.out.println(p);
            System.out.println("-----------------------------");
        }
    }
}

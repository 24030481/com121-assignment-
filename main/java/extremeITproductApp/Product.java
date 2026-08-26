/*
 * COM1321  Object Oriented Programming
 * ASSIGNMENT 1
 * STUDENT: Thabo Louis Mojela
 * STUDENT NUMBER: 24030481
 * SUPPORT CLASS  Product
 */

package extremeITproductApp;   

public class Product {

    private final String code;
    private final String name;
    private final String category;
    private double price;
    private int stock, warranty;

    // Constructor
    public Product(String code, String name, String category, double price, int stock, int warranty) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.warranty = warranty;
    }

    // Getters
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public int getWarranty() { return warranty; }

    // Setters
    public void setPrice(double price) { this.price = price; }
    public void setStock(int stock) { this.stock = stock; }
    public void setWarranty(int warranty) { this.warranty = warranty; }

    // Display product details
    @Override
    public String toString() {
        return "Code: " + code +
               "\nName: " + name +
               "\nCategory: " + category +
               "\nPrice: R" + price +
               "\nStock: " + stock +
               "\nWarranty: " + warranty + " months";
    }
}


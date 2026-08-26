/*
 * COM1321  Object Oriented Programming
 * ASSIGNMENT 1
 * STUDENT: Thabo Louis Mojela
 * STUDENT NUMBER: 24030481
 * SUPPORT CLASS  ReportData
 */

package extremeITproductApp;

public class ReportData {
    private final String code;
    private final String name;
    private final String category;
    private final double price;
    private final int stock;
    private final int warranty;

    public ReportData(String code, String name, String category, double price, int stock, int warranty) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.warranty = warranty;
    }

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

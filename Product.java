// Product Price Validation: Private price, stock. Methods: setPrice(>0), setStock(>=0).
public class Product {
    private double price;
    private int stock;

    // Method to set price with validation
    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
            System.out.println("Price set to: $" + price);
        } else {
            System.out.println("Price must be positive.");
        }
    }

    // Method to set stock with validation
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
            System.out.println("Stock set to: " + stock);
        } else {
            System.out.println("Stock must be non-negative.");
        }
    }

    // Method to get price
    public double getPrice() {
        return price;
    }

    // Method to get stock
    public int getStock() {
        return stock;
    }

    // Main method for demonstration
    public static void main(String[] args) {
        Product product = new Product();
        product.setPrice(100.0);
        product.setStock(10);
        System.out.println("Product Price: $" + product.getPrice() + ", Stock: " + product.getStock());
        product.setPrice(-50.0); // Should fail
        product.setStock(-5); // Should fail
    }
}
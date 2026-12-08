
import java.util.*;

class Product {
    String name;
    int price, qty;

    Product(String name, int price, int qty) {
        this.name = name;
        this.price = price;
        this.qty = qty;
    }
}

class App2 {
    public static void main(String[] args) {

        ArrayList<Product> cart = new ArrayList<>();

        
        cart.add(new Product("Laptop", 50000, 1));
        cart.add(new Product("Mouse", 500, 2));
        cart.add(new Product("Keyboard", 1000, 1));

       
        cart.get(0).qty = 2;

       
        cart.removeIf(p -> p.name.equals("Mouse"));

        int total = 0;

        System.out.println("Shopping Cart:");
        for (Product p : cart) {
            int amount = p.price * p.qty;
            total += amount;
            System.out.println(p.name + " " + p.price + " " + p.qty + " " + amount);
        }

        System.out.println("Total Amount: " + total);
    }
}


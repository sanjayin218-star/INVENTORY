
import java.util.*;

class Item {
    String code;
    String name;
    double price;
    int quantity;

    Item(String code, String name, double price, int quantity) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String toString() {
        return "Code: " + code +
               ", Name: " + name +
               ", Price: " + price +
               ", Quantity: " + quantity;
    }
}

public class Inventory {

    public static void main(String[] args) {

        HashMap<String, Item> inventory = new HashMap<>();

       
        inventory.put("I101", new Item("I101", "Laptop", 50000, 5));
        inventory.put("I102", new Item("I102", "Mouse", 500, 3));
        inventory.put("I103", new Item("I103", "Keyboard", 1200, 10));
        inventory.put("I104", new Item("I104", "Monitor", 12000, 2));
        inventory.put("I105", new Item("I105", "Headphones", 2000, 8));

        
        System.out.println("===== INVENTORY =====");
        for (Item item : inventory.values()) {
            System.out.println(item);
        }

        
        List<Item> items = new ArrayList<>(inventory.values());

        System.out.println("\n===== SORT BY NAME =====");
        items.sort(Comparator.comparing(i -> i.name));
        for (Item item : items) {
            System.out.println(item);
        }

       
        System.out.println("\n===== SORT BY PRICE =====");
        items.sort(Comparator.comparingDouble(i -> i.price));
        for (Item item : items) {
            System.out.println(item);
        }

       
        System.out.println("\n===== SORT BY QUANTITY =====");
        items.sort(Comparator.comparingInt(i -> i.quantity));
        for (Item item : items) {
            System.out.println(item);
        }

        
        System.out.println("\n===== LOW STOCK REPORT =====");

        for (Item item : inventory.values()) {
            if (item.quantity < 5) {
                System.out.println(item);
            }
        }
    }
}

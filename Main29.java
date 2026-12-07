import java.util.ArrayList;

class MenuItem {
    private String name;
    private double price;
    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
}

class Customer {
    private String name;
    private int customerId;

    Customer(String name, int customerId) {
        this.name = name;
        this.customerId = customerId;
    }

    public String getName() { return name; }
    public int getCustomerId() { return customerId; }
}

class Order {
    private Customer customer;
    private ArrayList<MenuItem> items = new ArrayList<>();

    Order(Customer customer) {
        this.customer = customer;
    }

    public void addItem(MenuItem item) {
        items.add(item);
        System.out.println(item.getName() + " added to order.");
    }

    public void calculateBill() {
        double total = 0;

        System.out.println("\n--- Order Details ---");
        System.out.println("Customer: " + customer.getName());

        for (MenuItem item : items) {
            System.out.println(item.getName() + " - Rs." +
                               item.getPrice());
            total += item.getPrice();
        }

        System.out.println("Total Amount: Rs." + total);

        double discount = 0;
        if (total >= 500) {
            discount = total * 0.10;
            System.out.println("Discount (10%): Rs." + discount);
        }

        System.out.println("Final Bill: Rs." + (total - discount));
    }
}

class Restaurant {
    private ArrayList<MenuItem> menu = new ArrayList<>();

    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    public void displayMenu() {
        System.out.println("--- Restaurant Menu ---");
        for (MenuItem item : menu) {
            System.out.println(item.getName() + " - Rs." +
                               item.getPrice());
        }
    }
}

public class Main29 {
    public static void main(String[] args) {

        Restaurant restaurant = new Restaurant();

        MenuItem m1 = new MenuItem("Pizza", 250);
        MenuItem m2 = new MenuItem("Burger", 150);
        MenuItem m3 = new MenuItem("Pasta", 200);

        restaurant.addMenuItem(m1);
        restaurant.addMenuItem(m2);
        restaurant.addMenuItem(m3);

        restaurant.displayMenu();

        Customer customer = new Customer("Arun", 101);
        Order order = new Order(customer);

        System.out.println("\n--- Placing Order ---");
        order.addItem(m1);
        order.addItem(m2);
        order.addItem(m3);

        order.calculateBill();
    }
}

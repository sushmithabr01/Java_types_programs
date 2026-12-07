class Product {
    int productId;
    String name;
    double price;
    int quantity;
    Product(int productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    double calculateTotalPrice() {
        return price * quantity;
    }
    double calculateDiscount() {
        if (quantity >= 10) {
            return calculateTotalPrice() * 0.20;
        }
        else if (quantity >= 5) {
            return calculateTotalPrice() * 0.10;
        }
        else {
            return 0;
        }
    }
    double calculateFinalAmount() {
        return calculateTotalPrice() - calculateDiscount();
    }
    void generateBill() {
        System.out.println("\n======= PRODUCT BILL =======");
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Price per Item: Rs." + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: Rs." + calculateTotalPrice());
        System.out.println("Discount: Rs." + calculateDiscount());
        System.out.println("Final Amount: Rs." + calculateFinalAmount());
        System.out.println("============================");
    }
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000, 2);
        Product p2 = new Product(102, "Mouse", 500, 6);
        Product p3 = new Product(103, "Keyboard", 1000, 12);
        p1.generateBill();
        p2.generateBill();
        p3.generateBill();
    }
}

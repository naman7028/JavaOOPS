class Product {
    private String productName;
    private double price;

    public Product(String name, double price) {
        this.productName = name;
        this.price = price;
    }

    public String getName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }
}

class Order {
    private int orderId;
    private Product[] products;
    private int productCount = 0;

    public Order(int orderId, int maxProducts) {
        this.orderId = orderId;
        this.products = new Product[maxProducts];
    }

    // Aggregation: Order stores multiple product references
    public void addProduct(Product p) {
        products[productCount++] = p;
        System.out.println("Added Product: " + p.getName() + " to Order #" + orderId);
    }

    public double calculateTotal() {
        double total = 0;
        for (int i = 0; i < productCount; i++) {
            total += products[i].getPrice();
        }
        return total;
    }

    public void showOrderDetails() {
        System.out.println("\nOrder ID: " + orderId);
        System.out.println("Products:");
        for (int i = 0; i < productCount; i++) {
            System.out.println(" - " + products[i].getName() + "  ₹" + products[i].getPrice());
        }
        System.out.println("Total Amount: ₹" + calculateTotal());
    }
}

class Customer {
    private String name;
    private Order[] orders;
    private int orderCount = 0;

    public Customer(String name, int maxOrders) {
        this.name = name;
        this.orders = new Order[maxOrders];
    }

    // Communication: Customer places an Order
    public Order placeOrder(int orderId, int maxProducts) {
        Order newOrder = new Order(orderId, maxProducts);
        orders[orderCount++] = newOrder;
        System.out.println("\nCustomer " + name + " placed Order #" + orderId);
        return newOrder;
    }

    public void showCustomerOrders() {
        System.out.println("\n=== Orders for Customer: " + name + " ===");
        for (int i = 0; i < orderCount; i++) {
            orders[i].showOrderDetails();
        }
    }
}

public class EcommerceSystem {
    public static void main(String[] args) {

        // Create customer
        Customer c1 = new Customer("Naman", 5);

        // Product list (can exist independently)
        Product p1 = new Product("Laptop", 55000);
        Product p2 = new Product("Mouse", 700);
        Product p3 = new Product("Keyboard", 1500);
        Product p4 = new Product("Phone", 25000);

        // Customer places an order
        Order order1 = c1.placeOrder(101, 10);
        order1.addProduct(p1);
        order1.addProduct(p2);

        // Customer places another order
        Order order2 = c1.placeOrder(102, 10);
        order2.addProduct(p4);
        order2.addProduct(p3);

        // Show all order details for the customer
        c1.showCustomerOrders();
    }
}

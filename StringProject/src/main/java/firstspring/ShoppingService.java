package firstspring;

public class ShoppingService {
    public void addToCart(String item) {
        System.out.println("Adding " + item + " to cart");
    }

    public void makePayment(double amount) {
        System.out.println("Making payment of Rs." + amount);
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid payment amount");
        }
    }

    public void placeOrder() {
        System.out.println("Order placed successfully");
    }
}
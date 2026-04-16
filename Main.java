interface Payment {
    void pay(double amount);
    String paymentStatus();
}
class UPIPayment implements Payment {
    private String upiId;
    private boolean status;
    public UPIPayment(String upiId) {
        this.upiId = upiId;   // this keyword
        this.status = false;
    }
    public void pay(double amount) {
        status = true;
        System.out.println("Paid Rs. " + amount + " using UPI ID: " + upiId);
    }
    public String paymentStatus() {
        return status ? "Payment Successful" : "Payment Pending";
    }
}
class CashPayment implements Payment {
    private boolean status;
    public CashPayment() {
        this.status = false;
    }
    public void pay(double amount) {
        status = true;
        System.out.println("Cash payment of Rs. " + amount + " received");
    }
    public String paymentStatus() {
        return status ? "Payment Successful" : "Payment Pending";
    }
}
class FoodOrder {
    private String foodName;
    private double price;
    private Payment payment;   // Composition (HAS-A)
    public FoodOrder(String foodName, double price, Payment payment) {
        this.foodName = foodName;
        this.price = price;
        this.payment = payment;
    }

    public void placeOrder() {
        System.out.println("Food Item: " + foodName);
        System.out.println("Price: Rs. " + price);
        payment.pay(price);
        System.out.println(payment.paymentStatus());
    }
}
public class Main {
    public static void main(String[] args) {
        Payment upi = new UPIPayment("student@upi");
        FoodOrder order1 = new FoodOrder("Dosa", 280, upi);
        order1.placeOrder();
        System.out.println();
        Payment cash = new CashPayment();
        FoodOrder order2 = new FoodOrder("Idli", 250, cash);
        order2.placeOrder();
    }
}

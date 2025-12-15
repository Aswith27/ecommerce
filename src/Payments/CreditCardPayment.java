package Payments;
interface Payment {
    void pay(double amount);
}
public class CreditCardPayment implements Payment {

    private String cardNumber;

    CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    public void pay(double amount) {
        System.out.println(
            "Paid ₹" + amount +
            " using Credit Card ending with " +
            cardNumber.substring(cardNumber.length() - 4)
        );
    }
	public static void processPayment(String method, String details, double amount) {
		// TODO Auto-generated method stub
		
	}
}
class UPIPayment implements Payment {

    private String upiId;

    UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI ID: " + upiId);
    }
}
class CashOnDelivery implements Payment {
    public void pay(double amount) {
        System.out.println("Cash on Delivery selected. Amount due: ₹" + amount);
    }
}
class PaymentFactory {

    static Payment getPaymentMethod(String type, String details) {

        switch (type.toUpperCase()) {

            case "CARD":
                return new CreditCardPayment(details);

            case "UPI":
                return new UPIPayment(details);

            case "COD":
                return new CashOnDelivery();

            default:
                throw new IllegalArgumentException("Invalid payment method");
        }
    }
}
 class CheckoutService {

    public static void processPayment(String method,
                                      String details,
                                      double totalAmount) {

        Payment payment =
                PaymentFactory.getPaymentMethod(method, details);
        payment.pay(totalAmount);
    }
}

abstract class Payment {
    private double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    double getAmount() {
        return amount;
    }

    abstract double calculateFee();

    abstract String getType();

    void showReceipt() {
        System.out.println(getType() + "| Amount: " + amount + " |Fee: " + calculateFee());
    }
}

class cardPayment extends Payment {
    private String cardType;

    cardPayment(double amount, String cardType) {
        super(amount);
        this.cardType = cardType;
    }

    double calculateFee() {
        return 0.02 * getAmount();
    }

    String getType() {
        return "Card (" + cardType + " )";
    }
}

class MobilePayment extends Payment {
    private String provider;

    MobilePayment(double amount, String provider) {
        super(amount);
        this.provider = provider;
    }

    double calculateFee() {
        return 10 + getAmount() * 0.01;
    }

    String getType() {
        return "Mobile (" + provider + ")";
    }
}

public class PaymentTest {
    public static void main(String[] args) {
        Payment[] p = new Payment[3];
        p[0] = new cardPayment(1000, "Visa");
        p[1] = new MobilePayment(500, "Bkash");
        p[2] = new cardPayment(2500, "Master");
        double total = 0;
        for (int i = 0; i < p.length; i++) {
            p[i].showReceipt();
            total += p[i].calculateFee();
        }

        System.out.println("Total fee: " + total);

    }
}

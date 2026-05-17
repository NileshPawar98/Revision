package AbstractionUsingInterface;

interface Payment {
    void pay();
}

class UpiPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("Paying using UPI");
    }
}

public class Mainapp1 {
    public static void main(String[] args) {
        Payment p = new UpiPayment();
        p.pay();  // Output: Paying using UPI
    }
}

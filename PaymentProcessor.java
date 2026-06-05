import java.util.ArrayList;
import java.util.List;

public class PaymentProcessor {

    public List<Payment> payments = new ArrayList<Payment>();

    public void AddNewPayment(Payment payment) {
        this.payments.add(payment);
    }

    public void RetrievePayments(String status) {
        int size = this.payments.size();
        if (status.equals("PENDING") || status.equals("SUCCESS") || status.equals("FAILED")) {

            for (int i = 0; i < size; i++) {
                if(this.payments.get(i).getStatus().equals(status))
                    System.out.println(this.payments.get(i).toString());
            }
        }

        for (int i = 0; i < size; i++) {
            System.out.println(this.payments.get(i).toString());
        }
    }
    public int totalNumberPayments() {
        return this.payments.size();
    }
    public int totalNumberSuccessfulPayments() {
        int size = this.payments.size();
        int cd = 0;//successful payments
        for (int i = 0; i < size; i++) {
            if (this.payments.get(i).getStatus().equals("SUCCESS"))
                cd++;
        }
        return cd;
    }
    public double averageSuccessfulPayments() {
        int size = this.payments.size();
        int success = totalNumberSuccessfulPayments();
        return success/size;
    }

    //main class
    public class Main {
        public static void main(String[] args) {
            //String id, String currency, double amount, String orderStatus
            //CREATE PAYMENTS
            Payment payment1 = new Payment("1", "SUS", 3.00, "SUCESS");
            Payment payment2 = new Payment("2", "BOB", 8.00, "PENDING");
            Payment payment3 = new Payment("3", "BOB", 2.00, "FAILED");
            Payment payment4 = new Payment("4", "SUS", 3.30, "SUCESS");
            Payment payment5 = new Payment("5", "CCC", 6.00, "SUCESS");
            //PROCESS PAYMENTS
            PaymentProcessor pp = new PaymentProcessor();
            pp.AddNewPayment(payment1);
            pp.AddNewPayment(payment2);
            pp.AddNewPayment(payment3);
            pp.AddNewPayment(payment4);
            pp.AddNewPayment(payment5);
            //CALCULATE STATISTICS
            System.out.println(pp.totalNumberPayments());
            System.out.println(pp.totalNumberSuccessfulPayments());
            System.out.println(pp.averageSuccessfulPayments());
        }
    }
}

public class Payment {


    public String getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }


    public void setId(String id) {
        this.id = id;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "amount=" + amount +
                ", currency='" + currency + '\'' +
                ", id='" + id + '\'' +
                '}';
    }
//    public String getStatus(String status) {
//        return OrderStatus.;
//    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String status;
    public double amount;
    public String currency;
    public String id;

    public enum OrderStatus {
        PENDING,
        SUCCESS,
        FAILED,
    }

    public Payment(String id, String currency, double amount, String orderStatus) {
        this.id = id;
        this.currency = currency;
        this.amount = amount;
        if (orderStatus.equals("SUCCESS")) {
            this.status = OrderStatus.SUCCESS.name();
        }
        if (orderStatus.equals("PENDING")) {
            this.status = OrderStatus.SUCCESS.name();
        }
        if (orderStatus.equals("FAILED")) {
            this.status = OrderStatus.SUCCESS.name();
        }
    }
}

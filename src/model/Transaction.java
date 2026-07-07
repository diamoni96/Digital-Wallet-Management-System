package model;

public class Transaction {    private int transactionId;
    private String senderPhone;
    private String receiverPhone;
    private String type;
    private double amount;
    private String dateTime;

    public Transaction() {
    }

    public Transaction(String senderPhone, String receiverPhone, String type, double amount, String dateTime) {
        this.senderPhone = senderPhone;
        this.receiverPhone = receiverPhone;
        this.type = type;
        this.amount = amount;
        this.dateTime = dateTime;
    }

    public Transaction(int transactionId, String senderPhone, String receiverPhone, String type, double amount, String dateTime) {
        this.transactionId = transactionId;
        this.senderPhone = senderPhone;
        this.receiverPhone = receiverPhone;
        this.type = type;
        this.amount = amount;
        this.dateTime = dateTime;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public String getSenderPhone() {
        return senderPhone;
    }

    public void setSenderPhone(String senderPhone) {
        this.senderPhone = senderPhone;
    }

    public String getReceiverPhone() {
        return receiverPhone;
    }

    public void setReceiverPhone(String receiverPhone) {
        this.receiverPhone = receiverPhone;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    @Override
    public String toString() {
        return "Transaction ID: " + transactionId +
                ", Type: " + type +
                ", Amount: " + amount +
                ", Sender: " + senderPhone +
                ", Receiver: " + receiverPhone +
                ", Date: " + dateTime;
    }
}


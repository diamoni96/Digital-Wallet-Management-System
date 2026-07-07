package model;

public class User {
    private int id;
    private String name;
    private String phone;
    private String pin;
    private double balance;

    public User() {
    }

    public User(String name, String phone, String pin, double balance) {
        this.name = name;
        this.phone = phone;
        this.pin = pin;
        this.balance = balance;
    }

    public User(int id, String name, String phone, String pin, double balance) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.pin = pin;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "User ID: " + id +
                ", Name: " + name +
                ", Phone: " + phone +
                ", Balance: " + balance;
    }
}
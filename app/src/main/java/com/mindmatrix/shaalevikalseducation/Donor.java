package com.mindmatrix.shaalevikalseducation;

public class Donor {
    private String id;
    private String name;
    private double amount;
    private String itemDonated;

    public Donor() {}

    public Donor(String id, String name, double amount, String itemDonated) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.itemDonated = itemDonated;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getItemDonated() { return itemDonated; }
    public void setItemDonated(String itemDonated) { this.itemDonated = itemDonated; }
}

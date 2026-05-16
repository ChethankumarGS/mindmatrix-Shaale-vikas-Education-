package com.mindmatrix.shaalevikalseducation;

public class Need {
    private String id;
    private String title;
    private String description;
    private double costEstimate;
    private double collectedAmount;
    private String status;

    public Need() {}

    public Need(String id, String title, String description, double costEstimate, double collectedAmount, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.costEstimate = costEstimate;
        this.collectedAmount = collectedAmount;
        this.status = status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getCostEstimate() { return costEstimate; }
    public void setCostEstimate(double costEstimate) { this.costEstimate = costEstimate; }

    public double getCollectedAmount() { return collectedAmount; }
    public void setCollectedAmount(double collectedAmount) { this.collectedAmount = collectedAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

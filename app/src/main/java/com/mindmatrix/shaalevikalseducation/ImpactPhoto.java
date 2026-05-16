package com.mindmatrix.shaalevikalseducation;

public class ImpactPhoto {
    private String id;
    private String title;
    private String beforeUrl;
    private String afterUrl;
    private String date;
    private String description;

    public ImpactPhoto() {}

    public ImpactPhoto(String id, String title, String beforeUrl, String afterUrl, String date, String description) {
        this.id = id;
        this.title = title;
        this.beforeUrl = beforeUrl;
        this.afterUrl = afterUrl;
        this.date = date;
        this.description = description;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getBeforeUrl() { return beforeUrl; }
    public void setBeforeUrl(String beforeUrl) { this.beforeUrl = beforeUrl; }

    public String getAfterUrl() { return afterUrl; }
    public void setAfterUrl(String afterUrl) { this.afterUrl = afterUrl; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

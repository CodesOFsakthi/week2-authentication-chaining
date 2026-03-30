package com.capgemini.apitesting.week2.post;

public class Book {

    private int id;
    private String title;
    private String description;
    private int pageCount;
    private String excerpt;
    private String publishDate;

    // Constructor
    public Book(int id, String title, String description, int pageCount, String excerpt, String publishDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.pageCount = pageCount;
        this.excerpt = excerpt;
        this.publishDate = publishDate;
    }

    // Getters (optional)
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public int getPageCount() {
        return pageCount;
    }
    public String getExcerpt() {
        return excerpt;
    }
    public String getPublishDate() {
        return publishDate;
    }
}
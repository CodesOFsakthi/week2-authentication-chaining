package com.capgemini.apitesting.week2.post;

public class CoverPhoto {

    private int id;
    private int idBook;
    private String url;

    // Constructor
    public CoverPhoto(int id, int idBook, String url) {
        this.id = id;
        this.idBook = idBook;
        this.url = url;
    }

    // Getters (optional)
    public int getId() {
        return id;
    }

    public int getIdBook() {
        return idBook;
    }

    public String getUrl() {
        return url;
    }
}
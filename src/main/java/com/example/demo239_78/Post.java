package com.example.demo239_78;

import java.util.Date;

public class Post {
    public long id;
    public String title;
    public int price;
    public String author;
    public String message;
    public Date createdAt;
    public Date updatedAt;

    public Post() {
    }

    public Post(String title, int price, String author, String message) {
        this.title = title;
        this.price = price;
        this.author = author;
        this.message = message;
    }

    public Post(Date updatedAt, Date createdAt, String message, String author, int price, String title, long id) {
        this.updatedAt = updatedAt;
        this.createdAt = createdAt;
        this.message = message;
        this.author = author;
        this.price = price;
        this.title = title;
        this.id = id;
    }


    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getPrice() {
        return price;
    }

    public String getAuthor() {
        return author;
    }

    public String getMessage() {
        return message;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }
}

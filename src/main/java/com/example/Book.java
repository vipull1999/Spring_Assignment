package com.example;

public class Book {
    private int bid;
    private String bname;

    public void setBid(int bid) {
        this.bid = bid;
    }

    public void setBname(String bname) {
        this.bname = bname;
    }

    public void printDetails() {
        System.out.println("Book ID: " + bid);
        System.out.println("Book Name: " + bname);
    }
}

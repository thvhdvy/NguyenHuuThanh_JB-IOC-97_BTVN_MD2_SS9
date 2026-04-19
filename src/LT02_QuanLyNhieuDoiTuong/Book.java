package LT02_QuanLyNhieuDoiTuong;

public class Book {
    public String title;
    public String author;
    public double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void printInfo() {
        System.out.print("Title: " + this.title + ", Author: " + this.author + ", Price: " + this.price);
    }
}
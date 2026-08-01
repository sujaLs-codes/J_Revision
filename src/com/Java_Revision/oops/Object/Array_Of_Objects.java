package com.Java_Revision.oops.Object;

public class Array_Of_Objects {
    public static void main(String[] args) {
        Book[] books;
        books = new Book[3];
        books[0] = new Book(101, "Java Basics");
        books[1] = new Book(102, "Data Structures");
        books[2] = new Book(103, "Operating System");

        System.out.println("Book details:");
        for (int i = 0; i < books.length; i++) {
            books[i].display();
        }
    }
}

class Book {
    public int bookId;
    public String title;

    Book(int bookId, String title) {
        this.bookId = bookId;
        this.title = title;
    }

    public void display() {
        System.out.println("Book ID : " + bookId + ", Title : " + title);
    }
}


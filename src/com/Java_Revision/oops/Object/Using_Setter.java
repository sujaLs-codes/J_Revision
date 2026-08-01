package com.Java_Revision.oops.Object;

public class Using_Setter {
    public static void main(String[] args) {
        Books[] books = new Books[3];
        books[0] = new Books();
        books[1] = new Books();
        books[2] = new Books();

        books[0].setData(201, "java Language");
        books[1].setData(202, "Algorithms");
        books[2].setData(203, "Database Systems");

        System.out.print("Book details : ");
        for (int i = 0; i < books.length; i++) {
            books[i].display();
        }
    }
}

class Books {
    public int bookId;
    public String title;

    //Setter method to set the data
    public void setData (int bookId, String title) {
        this.bookId = bookId;
        this.title = title;
    }

    public void display() {
        System.out.println("Book ID : " + bookId + ", Title : " + title);
    }
}

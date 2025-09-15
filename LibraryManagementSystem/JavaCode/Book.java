package JavaCode;
import java.util.ArrayList;
import java.util.Scanner;

public class Book {
    String title;
    String author;
    boolean isAvailable;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    void displayInfo() {
        System.out.println(title + " by " + author + " - " + (isAvailable ? "Available" : "Checked Out"));
    }
}
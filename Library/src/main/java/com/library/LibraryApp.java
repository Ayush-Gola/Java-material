package com.library;

import java.util.List;

public class LibraryApp {
    public static void main(String[] args) {
        BookDAO dao = new BookDAO();

        
        dao.insertBook(101, "Java Basics", "A. Kumar", true);
        dao.insertBook(102, "Advanced Java", "B. Sharma", true);

        
        System.out.println("Available Books:");
        List<String> books = dao.getAvailableBooks();
        for (String book : books) {
            System.out.println(book);
        }


       
        
        dao.updateAvailability(101, false);

        
        System.out.println("\nAvailable Books After Update:");
        books = dao.getAvailableBooks();
        for (String book : books) {
            System.out.println(book);
        }

    }
}

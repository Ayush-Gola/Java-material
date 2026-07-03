package day3;

import java.util.*;
import java.util.stream.*;

class Book {
    String title;
    String author;
    double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
}

public class BookPriceAggregator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        List<Book> books = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] parts = line.split(" ");

            String title = parts[0];
            String priceStr = parts[parts.length - 1];
            double price = Double.parseDouble(priceStr);

            String author = String.join(" ", Arrays.copyOfRange(parts, 1, parts.length - 1));

            books.add(new Book(title, author, price));
        }

        double total = books.stream()
                .filter(book -> book.author.equalsIgnoreCase("J.K. Rowling"))
                .mapToDouble(book -> book.price)
                .sum();

        System.out.println(total);
    }
}

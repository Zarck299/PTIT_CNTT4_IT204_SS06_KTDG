package service;

import java.util.ArrayList;
import java.util.List;
import model.Book;

public class BookService {
    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();

        list.add(new Book(1, "Sherlock Holmes", "Sir Arthur ConanDoyle", 100000.0));
        list.add(new Book(2, "Am thuc 365", "Nguyen Thanh Nam", 75000.0));
        list.add(new Book(3, "Pokemon Special", "Hidenori Masato", 20000.0));

        return list;
    }
}

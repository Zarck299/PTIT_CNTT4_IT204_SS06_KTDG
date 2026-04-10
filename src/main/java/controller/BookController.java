package controller;

import model.Book;
import service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class BookController {
    private final BookService bookService = new BookService();
    @GetMapping(" /baitap/books")
    public String showBooks(Model model) {
        List<Book> list = bookService.getAllBooks();
        model.addAttribute("bookList", list);
        return "book-list";
    }
}

package com.hutech.demo.controller;

import com.hutech.demo.model.Book;
import com.hutech.demo.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getAll() {
        return bookService.getAllBooks();
    }

    @PostMapping
    public String add(@RequestBody Book book) {
        bookService.addBook(book);
        return "Đã thêm sách";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        bookService.deleteBook(id);
        return "Đã xóa sách";
    }
}

package com.hutech.demo.controller;

import com.hutech.demo.model.Book;
import com.hutech.demo.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookViewController {

    private final BookService bookService;

    public BookViewController(BookService bookService) {
        this.bookService = bookService;
    }

    // LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "books";
    }

    // FORM ADD
    @GetMapping("/add")
    public String addForm() {
        return "add-book";
    }

    // ADD
    @PostMapping("/add")
    public String add(@RequestParam String title,
                      @RequestParam String author) {
        bookService.addBook(new Book(0, title, author));
        return "redirect:/books";
    }

    // FORM EDIT
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model model) {
        model.addAttribute("book", bookService.getBookById(id));
        return "edit-book";
    }

    // EDIT
    @PostMapping("/edit/{id}")
    public String edit(@PathVariable int id,
                       @RequestParam String title,
                       @RequestParam String author) {
        bookService.updateBook(id, title, author);
        return "redirect:/books";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}

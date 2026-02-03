package com.hutech.demo.service;

import com.hutech.demo.model.Book;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private int nextId = 4; // để tự tăng ID

    // Tạo 3 sách mẫu khi start app
    @PostConstruct
    public void initData() {
        books.add(new Book(1, "Lập trình Java 21", "Tác giả Hutech"));
        books.add(new Book(2, "Spring Boot Không Lombok", "Tác giả Gemini"));
        books.add(new Book(3, "Hướng dẫn dùng Postman", "Tác giả Microservices"));
    }

    // Lấy tất cả sách
    public List<Book> getAllBooks() {
        return books;
    }

    // Lấy sách theo ID
    public Book getBookById(int id) {
        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Thêm sách (tự tăng ID)
    public void addBook(Book book) {
        book.setId(nextId++);
        books.add(book);
    }

    // Cập nhật sách
    public void updateBook(int id, String title, String author) {
        Book book = getBookById(id);
        if (book != null) {
            book.setTitle(title);
            book.setAuthor(author);
        }
    }

    // Xóa sách
    public void deleteBook(int id) {
        books.removeIf(b -> b.getId() == id);
    }
}

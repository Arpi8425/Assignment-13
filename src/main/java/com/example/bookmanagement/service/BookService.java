package com.example.bookmanagement.service;

import com.example.bookmanagement.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class BookService {
    private static final List<Book> books = new ArrayList<>();
    private static final AtomicInteger idCounter = new AtomicInteger(0);

    // Add book
    public Book addBook(Book book) {
        int id = idCounter.incrementAndGet();
        book.setId(id);
        books.add(book);
        return book;
    }

    // Get all books
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    // Get book by ID
    public Optional<Book> getBookById(Integer id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    // Update book
    public Optional<Book> updateBook(Integer id, Book updated) {
        return getBookById(id).map(existing -> {
            existing.setTitle(updated.getTitle());
            existing.setAuthor(updated.getAuthor());
            existing.setPrice(updated.getPrice());
            return existing;
        });
    }

    // Delete book
    public boolean deleteBook(Integer id) {
        return books.removeIf(b -> b.getId().equals(id));
    }

    // Find by author
    public List<Book> findByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor() != null && b.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }


    public List<Book> filterByPrice(Double price) {
        return books.stream()
                .filter(b -> b.getPrice() != null && b.getPrice() < price)
                .collect(Collectors.toList());
    }
}

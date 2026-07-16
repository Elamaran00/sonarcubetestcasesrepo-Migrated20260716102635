package com.example.bookstore.service;

import com.example.bookstore.entity.Book;
import com.example.bookstore.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book addBook(Book book) {
        Objects.requireNonNull(book, "book cannot be null");
        if (book.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
        if (book.getStock() < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        Objects.requireNonNull(id, "id cannot be null");
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    public List<Book> getBooksByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }

    public List<Book> getBooksBelowPrice(double price) {
        return bookRepository.findByPriceLessThan(price);
    }

    public Book updateBook(Long id, Book updatedBook) {
        Objects.requireNonNull(updatedBook, "updatedBook cannot be null");
        Book existingBook = getBookById(id);
        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setPrice(updatedBook.getPrice());
        existingBook.setStock(updatedBook.getStock());
        return bookRepository.save(existingBook);
    }

    public void deleteBook(Long id) {
        Book book = getBookById(id);
        bookRepository.delete(book);
    }

    public boolean isBookAvailable(Long id) {
        Book book = getBookById(id);
        return book.getStock() > 0;
    }
}

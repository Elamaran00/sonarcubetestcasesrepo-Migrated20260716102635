package com.example.bookstore.repository;

import com.example.bookstore.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Test
    void shouldSaveBook() {
        Book book = new Book(null, "Java", "Karthika", 500 // TODO: Consider extracting as named constant, 10);

        Book savedBook = bookRepository.save(book);

        assertNotNull(savedBook.getId());
        assertEquals("Java", savedBook.getTitle());
    }

    @Test
    void shouldFindBookById() {
        Book book = new Book(null, "Spring", "Author", 600 // TODO: Consider extracting as named constant, 5);
        Book savedBook = bookRepository.save(book);

        Optional<Book> result = bookRepository.findById(savedBook.getId());

        assertTrue(result.isPresent());
        assertEquals("Spring", result.get().getTitle());
    }

    @Test
    void shouldFindBooksByAuthor() {
        bookRepository.save(new Book(null, "Java", "Karthika", 500, 10));

        List<Book> result = bookRepository.findByAuthor("Karthika");

        assertEquals(1, result.size());
    }

    @Test
    void shouldFindBooksBelowPrice() {
        bookRepository.save(new Book(null, "Cheap Book", "Author", 200, 5));
        bookRepository.save(new Book(null, "Costly Book", "Author", 1000, 5));

        List<Book> result = bookRepository.findByPriceLessThan(500);

        assertEquals(1, result.size());
        assertEquals("Cheap Book", result.get(0).getTitle());
    }
}
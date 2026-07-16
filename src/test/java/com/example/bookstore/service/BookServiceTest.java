package com.example.bookstore.service;

import com.example.bookstore.entity.Book;
import com.example.bookstore.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void shouldAddBook() {
        Book book = new Book(null, "Java", "Karthika", 500 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant, 10);
        Book savedBook = new Book(1L, "Java", "Karthika", 500, 10);

        when(bookRepository.save(book)).thenReturn(savedBook);

        Book result = bookService.addBook(book);

        assertEquals(1L, result.getId());
        assertEquals("Java", result.getTitle());
        verify(bookRepository).save(book);
    }

    @Test
    void shouldThrowErrorWhenPriceIsZero() {
        Book book = new Book(null, "Java", "Karthika", 0, 10);

        assertThrows(IllegalArgumentException.class, () -> bookService.addBook(book));
    }

    @Test
    void shouldThrowErrorWhenStockIsNegative() {
        Book book = new Book(null, "Java", "Karthika", 500, -1);

        assertThrows(IllegalArgumentException.class, () -> bookService.addBook(book));
    }

    @Test
    void shouldGetAllBooks() {
        Book book = new Book(1L, "Spring Boot", "Author", 700, 5);

        when(bookRepository.findAll()).thenReturn(List.of(book));

        List<Book> result = bookService.getAllBooks();

        assertEquals(1, result.size());
        assertEquals("Spring Boot", result.get(0).getTitle());
    }

    @Test
    void shouldGetBookById() {
        Book book = new Book(1L, "JUnit", "Tester", 300, 4);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Book result = bookService.getBookById(1L);

        assertEquals("JUnit", result.getTitle());
    }

    @Test
    void shouldThrowErrorWhenBookNotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> bookService.getBookById(99L));
    }

    @Test
    void shouldUpdateBook() {
        Book oldBook = new Book(1L, "Old", "Old Author", 100, 2);
        Book updatedBook = new Book(null, "New", "New Author", 200, 5);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(oldBook));
        when(bookRepository.save(oldBook)).thenReturn(oldBook);

        Book result = bookService.updateBook(1L, updatedBook);

        assertEquals("New", result.getTitle());
        assertEquals("New Author", result.getAuthor());
        assertEquals(200, result.getPrice());
        assertEquals(5, result.getStock());
    }

    @Test
    void shouldDeleteBook() {
        Book book = new Book(1L, "Java", "Karthika", 500, 10);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        bookService.deleteBook(1L);

        verify(bookRepository).delete(book);
    }

    @Test
    void shouldCheckBookAvailable() {
        Book book = new Book(1L, "Java", "Karthika", 500, 3);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        assertTrue(bookService.isBookAvailable(1L));
    }
}
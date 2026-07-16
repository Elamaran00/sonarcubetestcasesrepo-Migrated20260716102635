package com.example.bookstore.controller;

import com.example.bookstore.entity.Book;
import com.example.bookstore.service.BookService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService bookService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldAddBook() throws Exception {
        Book book = new Book(null, "Java", "Karthika", 500 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant, 10);
        Book savedBook = new Book(1L, "Java", "Karthika", 500, 10);

        when(bookService.addBook(any(Book.class))).thenReturn(savedBook);

        mockMvc.perform(post("/api/books")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(book)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Java"));
    }

    @Test
    void shouldGetAllBooks() throws Exception {
        Book book = new Book(1L, "Spring Boot", "Author", 700, 5);

        when(bookService.getAllBooks()).thenReturn(List.of(book));

        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Spring Boot"));
    }

    @Test
    void shouldGetBookById() throws Exception {
        Book book = new Book(1L, "JUnit", "Tester", 300, 4);

        when(bookService.getBookById(1L)).thenReturn(book);

        mockMvc.perform(get("/api/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("JUnit"));
    }

    @Test
    void shouldGetBooksByAuthor() throws Exception {
        Book book = new Book(1L, "Java", "Karthika", 500, 10);

        when(bookService.getBooksByAuthor("Karthika")).thenReturn(List.of(book));

        mockMvc.perform(get("/api/books/author/Karthika"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].author").value("Karthika"));
    }

    @Test
    void shouldGetBooksBelowPrice() throws Exception {
        Book book = new Book(1L, "Cheap Book", "Author", 200, 5);

        when(bookService.getBooksBelowPrice(500)).thenReturn(List.of(book));

        mockMvc.perform(get("/api/books/below-price/500"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].price").value(200));
    }

    @Test
    void shouldUpdateBook() throws Exception {
        Book book = new Book(null, "Updated", "Author", 800, 6);
        Book updatedBook = new Book(1L, "Updated", "Author", 800, 6);

        when(bookService.updateBook(eq(1L), any(Book.class))).thenReturn(updatedBook);

        mockMvc.perform(put("/api/books/1")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(book)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated"));
    }

    @Test
    void shouldDeleteBook() throws Exception {
        doNothing().when(bookService).deleteBook(1L);

        mockMvc.perform(delete("/api/books/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Book deleted successfully"));
    }

    @Test
    void shouldCheckBookAvailable() throws Exception {
        when(bookService.isBookAvailable(1L)).thenReturn(true);

        mockMvc.perform(get("/api/books/1/available"))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }
}
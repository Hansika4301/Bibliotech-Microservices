package com.bibliotech.book.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bibliotech.book.entity.Book;
import com.bibliotech.book.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    public Book addBook(Book book) {
        if (bookRepository.existsByIsbn(book.getIsbn())) {
            throw new RuntimeException("Book with this ISBN already exists");
        }

        book.setAvailableQuantity(book.getQuantity());

        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book updatedBook) {
        Book book = getBookById(id);

        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setIsbn(updatedBook.getIsbn());
        book.setQuantity(updatedBook.getQuantity());
        book.setAvailableQuantity(updatedBook.getAvailableQuantity());

        return bookRepository.save(book);
    }

    public void deleteBook(Long id) {
        Book book = getBookById(id);
        bookRepository.delete(book);
    }

    public Book issueBook(Long id) {
        Book book = getBookById(id);

        if (book.getAvailableQuantity() <= 0) {
            throw new RuntimeException("Book is not available");
        }

        book.setAvailableQuantity(book.getAvailableQuantity() - 1);

        return bookRepository.save(book);
    }

    public Book returnBook(Long id) {
        Book book = getBookById(id);

        if (book.getAvailableQuantity() < book.getQuantity()) {
            book.setAvailableQuantity(book.getAvailableQuantity() + 1);
        }

        return bookRepository.save(book);
    }
}
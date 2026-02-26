package com.lms.library.service.impl;

import com.lms.library.dao.BookRepository;
import com.lms.library.dto.BookDTO;
import com.lms.library.model.Book;
import com.lms.library.service.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public Book createBook(BookDTO dto) {
        log.info("Creating book: {}", dto.getBookName());
        Book book = Book.builder()
                .bookName(dto.getBookName())
                .genre(dto.getGenre())
                .author(dto.getAuthor())
                .available(true)
                .build();
        return bookRepository.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        log.info("Fetching all books");
        return bookRepository.findAll();
    }

    @Override
    public Book getBookById(Long id) {
        log.info("Fetching book with id: {}", id);
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    @Override
    public Book updateBook(Long id, BookDTO dto) {
        log.info("Updating book with id: {}", id);
        Book book = getBookById(id);
        book.setBookName(dto.getBookName());
        book.setGenre(dto.getGenre());
        book.setAuthor(dto.getAuthor());
        return bookRepository.save(book);
    }

    @Override
    public void deleteBook(Long id) {
        log.info("Deleting book with id: {}", id);
        bookRepository.deleteById(id);
    }
}
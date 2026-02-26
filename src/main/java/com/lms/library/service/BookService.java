package com.lms.library.service;

import com.lms.library.dto.BookDTO;
import com.lms.library.model.Book;
import java.util.List;

public interface BookService {
    Book createBook(BookDTO dto);
    List<Book> getAllBooks();
    Book getBookById(Long id);
    Book updateBook(Long id, BookDTO dto);
    void deleteBook(Long id);
}
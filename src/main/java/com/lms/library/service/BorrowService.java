package com.lms.library.service;

import com.lms.library.dto.BorrowRequestDTO;
import com.lms.library.model.BorrowRecord;

public interface BorrowService {
    BorrowRecord borrowBook(BorrowRequestDTO dto);
    BorrowRecord returnBook(BorrowRequestDTO dto);
}
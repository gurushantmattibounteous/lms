package com.lms.library.service.impl;

import com.lms.library.dao.BorrowRecordRepository;
import com.lms.library.dto.BorrowRequestDTO;
import com.lms.library.model.*;
import com.lms.library.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRecordRepository borrowRecordRepository;
    private final BookService bookService;
    private final MemberService memberService;

    @Override
    public BorrowRecord borrowBook(BorrowRequestDTO dto) {
        Book book = bookService.getBookById(dto.getBookId());
        Member member = memberService.getMemberById(dto.getMemberId());

        if (!book.isAvailable()) {
            throw new RuntimeException("Book is not available for borrowing");
        }

        book.setAvailable(false);
        // save the updated availability via bookService or directly

        BorrowRecord record = BorrowRecord.builder()
                .book(book)
                .member(member)
                .borrowTime(LocalDateTime.now())
                .build();

        log.info("Member {} borrowed book {}", member.getName(), book.getBookName());
        return borrowRecordRepository.save(record);
    }

    @Override
    public BorrowRecord returnBook(BorrowRequestDTO dto) {
        BorrowRecord record = borrowRecordRepository
                .findByBookIdAndReturnTimeIsNull(dto.getBookId())
                .orElseThrow(() -> new RuntimeException("No active borrow record found for this book"));

        record.setReturnTime(LocalDateTime.now());
        record.getBook().setAvailable(true);

        log.info("Book {} returned", record.getBook().getBookName());
        return borrowRecordRepository.save(record);
    }
}
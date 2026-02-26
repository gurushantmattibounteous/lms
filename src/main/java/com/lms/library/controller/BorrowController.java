package com.lms.library.controller;

import com.lms.library.dto.BorrowRequestDTO;
import com.lms.library.model.BorrowRecord;
import com.lms.library.service.BorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrow")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowService borrowService;

    @PostMapping("/borrow")
    public ResponseEntity<BorrowRecord> borrowBook(@RequestBody BorrowRequestDTO dto) {
        return ResponseEntity.ok(borrowService.borrowBook(dto));
    }

    @PostMapping("/return")
    public ResponseEntity<BorrowRecord> returnBook(@RequestBody BorrowRequestDTO dto) {
        return ResponseEntity.ok(borrowService.returnBook(dto));
    }
}
package com.lms.library.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data               // ✅ This generates getBookId() and getMemberId() automatically
@NoArgsConstructor
@AllArgsConstructor
public class BorrowRequestDTO {

    private Long bookId;    // → generates getBookId()
    private Long memberId;  // → generates getMemberId()
}
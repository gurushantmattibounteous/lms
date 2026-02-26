package com.lms.library.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemberDTO {

    @NotBlank(message = "Member name is required")
    private String name;
}
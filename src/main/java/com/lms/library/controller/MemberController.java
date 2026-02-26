package com.lms.library.controller;

import com.lms.library.dto.MemberDTO;
import com.lms.library.model.Member;
import com.lms.library.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<Member> addMember(@Valid @RequestBody MemberDTO dto) {
        return ResponseEntity.ok(memberService.addMember(dto));
    }

    @GetMapping
    public ResponseEntity<List<Member>> getAllMembers() {
        return ResponseEntity.ok(memberService.getAllMembers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
        return ResponseEntity.ok(memberService.getMemberById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> removeMember(@PathVariable Long id) {
        memberService.removeMember(id);
        return ResponseEntity.ok("Member removed successfully");
    }
}
package com.lms.library.service.impl;

import com.lms.library.dao.MemberRepository;
import com.lms.library.dto.MemberDTO;
import com.lms.library.model.Member;
import com.lms.library.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;

    @Override
    public Member addMember(MemberDTO dto) {
        log.info("Adding member: {}", dto.getName());
        Member member = new Member();
        member.setName(dto.getName());
        return memberRepository.save(member);
    }

    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));
    }

    @Override
    public void removeMember(Long id) {
        log.info("Removing member with id: {}", id);
        memberRepository.deleteById(id);
    }
}
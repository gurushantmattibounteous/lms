package com.lms.library.service;

import com.lms.library.dto.MemberDTO;
import com.lms.library.model.Member;
import java.util.List;

public interface MemberService {
    Member addMember(MemberDTO dto);
    List<Member> getAllMembers();
    Member getMemberById(Long id);
    void removeMember(Long id);
}
package org.example.librarymanagement.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.librarymanagement.model.Member;
import org.example.librarymanagement.service.MemberService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {
    private final MemberService memberService;

    @Override
    public List<Member> findAll() {
        return memberService.findAll();
    }

    @Override
    public Member save(Member member) {
        return memberService.save(member);
    }

    @Override
    public void deleteById(Integer id) {
        memberService.deleteById(id);
    }

    @Override
    public Member findById(Integer id) {
        return memberService.findById(id);
    }
}

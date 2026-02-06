package org.example.librarymanagement.service;

import org.example.librarymanagement.model.Member;

import java.util.List;

public interface MemberService {
    List<Member> findAll();

    Member save(Member member);

    void deleteById(Integer id);

    Member findById(Integer id);
}

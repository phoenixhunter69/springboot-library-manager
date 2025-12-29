package com.example.LIBRARY.service;

import com.example.LIBRARY.model.Member;
import com.example.LIBRARY.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    private final MemberRepository repository;

    public MemberService(MemberRepository repository) {
        this.repository = repository;
    }

    public List<Member> getAllMembers() {
        return repository.findAll();
    }

    public void addMember(Member member) {
        repository.save(member);
    }

    public void updateMember(int id, Member member) {
        repository.update(id, member);
    }

    public void deleteMember(int id) {
        repository.delete(id);
    }
}

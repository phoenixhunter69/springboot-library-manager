package com.example.LIBRARY.repository;

import com.example.LIBRARY.model.Member;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MemberRepository {

    // 🔥 IMPORTANT: static
    private static List<Member> members = new ArrayList<>();

    public List<Member> findAll() {
        return members;
    }

    public void save(Member member) {
        members.add(member);
    }

    public void update(int id, Member updatedMember) {
        for (Member m : members) {
            if (m.getId() == id) {
                m.setName(updatedMember.getName());
            }
        }
    }

    public void delete(int id) {
        members.removeIf(m -> m.getId() == id);
    }
}

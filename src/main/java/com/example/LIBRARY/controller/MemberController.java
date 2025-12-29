package com.example.LIBRARY.controller;

import com.example.LIBRARY.model.Member;
import com.example.LIBRARY.service.MemberService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    // POST /members
    @PostMapping
    public String addMember(@RequestBody Member member) {
        service.addMember(member);
        return "Member added successfully";
    }

    // GET /members
    @GetMapping
    public List<Member> getMembers() {
        return service.getAllMembers();
    }

    // PUT /members/{id}
    @PutMapping("/{id}")
    public String updateMember(@PathVariable int id, @RequestBody Member member) {
        service.updateMember(id, member);
        return "Member updated successfully";
    }

    // DELETE /members/{id}
    @DeleteMapping("/{id}")
    public String deleteMember(@PathVariable int id) {
        service.deleteMember(id);
        return "Member deleted successfully";
    }
}

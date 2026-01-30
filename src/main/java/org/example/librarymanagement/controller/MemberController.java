package org.example.librarymanagement.controller;

import lombok.RequiredArgsConstructor;
import org.example.librarymanagement.model.Member;
import org.example.librarymanagement.repository.BookRepository;
import org.example.librarymanagement.repository.MemberRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;


@Controller
@RequiredArgsConstructor
public class MemberController {
    private final MemberRepository memberRepository;

    @GetMapping("/members")
    public String members(ModelMap modelMap) {
        List<Member> members = memberRepository.findAll();
        modelMap.addAttribute("members", members);
        return "members";
    }

    @GetMapping("/members/delete")
    public String deleteMember(@RequestParam("id") Integer id) {
        memberRepository.deleteById(id);
        return "redirect:/members";
    }

    @GetMapping("/members/inspect")
    public String inspectMember(ModelMap modelMap, @RequestParam("id") Integer id){
        Member member = memberRepository.findById(id).orElse(null);
        modelMap.addAttribute("member", member);
        return "/memberInspect";
    }

    @GetMapping("/members/add")
    public String addMember(ModelMap modelMap) {
        modelMap.addAttribute("regDate", LocalDate.now());
        return "addMember";
    }

    @PostMapping("/members/add")
    public String addMember(@ModelAttribute Member member) {
        memberRepository.save(member);
        return "redirect:/members";
    }
}


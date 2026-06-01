package com.taskmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.taskmanagement.dto.TeamMemberDTO;
import com.taskmanagement.service.TeamMemberService;

@RestController
@RequestMapping("/api/members")
public class TeamMemberController {

    @Autowired
    private TeamMemberService memberService;

    @PostMapping
    public ResponseEntity<TeamMemberDTO> addMember(
            @RequestBody TeamMemberDTO dto) {

        return new ResponseEntity<>(
                memberService.addMember(dto),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TeamMemberDTO>> getAllMembers() {

        return ResponseEntity.ok(
                memberService.getAllMembers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeamMemberDTO> updateMember(
            @PathVariable Long id,
            @RequestBody TeamMemberDTO dto) {

        return ResponseEntity.ok(
                memberService.updateMember(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMember(
            @PathVariable Long id) {

        memberService.deleteMember(id);

        return ResponseEntity.ok(
                "Member Deleted Successfully");
    }
}
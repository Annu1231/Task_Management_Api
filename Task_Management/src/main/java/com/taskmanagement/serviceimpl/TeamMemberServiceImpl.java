package com.taskmanagement.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.taskmanagement.dto.TeamMemberDTO;
import com.taskmanagement.entity.TeamMember;
import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.repository.TeamMemberRepository;
import com.taskmanagement.service.TeamMemberService;

@Service
public class TeamMemberServiceImpl implements TeamMemberService {

    @Autowired
    private TeamMemberRepository memberRepository;

    @Override
    public TeamMemberDTO addMember(TeamMemberDTO dto) {

        TeamMember member = new TeamMember();

        member.setName(dto.getName());
        member.setEmail(dto.getEmail());
        member.setRole(dto.getRole());
        member.setDepartment(dto.getDepartment());

        TeamMember savedMember = memberRepository.save(member);

        return mapToDTO(savedMember);
    }

    @Override
    public List<TeamMemberDTO> getAllMembers() {

        return memberRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TeamMemberDTO updateMember(Long id, TeamMemberDTO dto) {

        TeamMember member = memberRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Member not found"));

        member.setName(dto.getName());
        member.setEmail(dto.getEmail());
        member.setRole(dto.getRole());
        member.setDepartment(dto.getDepartment());

        TeamMember updatedMember = memberRepository.save(member);

        return mapToDTO(updatedMember);
    }

    @Override
    public void deleteMember(Long id) {

        TeamMember member = memberRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Member not found"));

        memberRepository.delete(member);
    }

    private TeamMemberDTO mapToDTO(TeamMember member) {

        TeamMemberDTO dto = new TeamMemberDTO();

        dto.setName(member.getName());
        dto.setEmail(member.getEmail());
        dto.setRole(member.getRole());
        dto.setDepartment(member.getDepartment());

        return dto;
    }
}
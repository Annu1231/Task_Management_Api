package com.taskmanagement.service;

import java.util.List;
import com.taskmanagement.dto.TeamMemberDTO;

public interface TeamMemberService {

    TeamMemberDTO addMember(TeamMemberDTO dto);

    List<TeamMemberDTO> getAllMembers();

    TeamMemberDTO updateMember(Long id, TeamMemberDTO dto);

    void deleteMember(Long id);
}
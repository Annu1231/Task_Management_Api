package com.taskmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.taskmanagement.entity.TeamMember;

public interface TeamMemberRepository
        extends JpaRepository<TeamMember, Long> {

}
package com.sprintboard.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sprintboard.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}
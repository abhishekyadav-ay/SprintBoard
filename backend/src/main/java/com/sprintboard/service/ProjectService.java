package com.sprintboard.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sprintboard.entity.Project;
import com.sprintboard.repository.ProjectRepository;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    // Create a new project
    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    // Get all projects
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    // Get project by ID
    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }
    public Project updateProject(Long id, Project updatedProject) {

    Project existingProject = projectRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Project not found"));

    existingProject.setName(updatedProject.getName());
    existingProject.setDescription(updatedProject.getDescription());

    return projectRepository.save(existingProject);
}
    // Delete project
public void deleteProject(Long id) {

    Project existingProject = projectRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Project not found"));

    projectRepository.delete(existingProject);
}
}
package com.projectmanager.project_management_tool.repository;

import com.projectmanager.project_management_tool.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
}

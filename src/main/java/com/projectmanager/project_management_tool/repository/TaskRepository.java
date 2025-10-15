
package com.projectmanager.project_management_tool.repository;

import com.projectmanager.project_management_tool.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
}

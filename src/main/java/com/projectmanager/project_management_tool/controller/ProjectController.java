package com.projectmanager.project_management_tool.controller;

import com.projectmanager.project_management_tool.model.Project;
import com.projectmanager.project_management_tool.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.projectmanager.project_management_tool.model.Task;
import com.projectmanager.project_management_tool.service.TaskService;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ProjectController {

    private final ProjectService projectService;
    private final TaskService taskService;

    @Autowired
    public ProjectController(ProjectService projectService, TaskService taskService) {
        this.projectService = projectService;
        this.taskService = taskService;
    }

    @GetMapping({"/", "/projects"})
    public String showProjectList(Model model) {
        List<Project> projects = projectService.findAllProjects();
        model.addAttribute("projects", projects);
        return "projects";
    }

    @GetMapping("/projects/new")
    public String showAddProjectForm(Model model) {
        model.addAttribute("project", new Project());
        return "add-project";
    }

    @PostMapping("/projects/save")
    public String saveProject(@ModelAttribute("project") Project project) {
        projectService.saveProject(project);
        return "redirect:/projects";
    }

    @GetMapping("/projects/{id}")
    public String showProjectDetails(@PathVariable Long id, Model model) {
        Project project = projectService.findProjectById(id)
                .orElseThrow(() -> new IllegalArgumentException("Geçersiz Proje Id:" + id));

        model.addAttribute("project", project);
        model.addAttribute("newTask", new Task());

        return "project-details";
    }

    @PostMapping("/projects/{projectId}/tasks/save")
    public String saveTaskToProject(@PathVariable Long projectId, @ModelAttribute("newTask") Task task) {
        Project project = projectService.findProjectById(projectId)
                .orElseThrow(() -> new IllegalArgumentException("Geçersiz Proje Id:" + projectId));
        
        task.setProject(project);
        
        taskService.saveTask(task);
        
        return "redirect:/projects/" + projectId;
    }

    @GetMapping("/projects/delete/{id}")
    public String deleteProject(@PathVariable Long id) {
        projectService.deleteProjectById(id);
        return "redirect:/projects";
    }

    @GetMapping("/projects/{projectId}/tasks/delete/{taskId}")
    public String deleteTask(@PathVariable Long projectId, @PathVariable Long taskId) {
        taskService.deleteTaskById(taskId);
        return "redirect:/projects/" + projectId;
    }
}
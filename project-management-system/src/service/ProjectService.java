package service;

import domain.Project;
import domain.Task;
import domain.User;
import repository.ProjectRepository;
import java.time.LocalDate;
import java.util.List;

public class ProjectService {
    private ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public void createProject(int id, String name, String description) {
        Project project = new Project(id, name, description);
        projectRepository.add(project);
        System.out.println("✓ Project created: " + project.getName());
    }

    public void updateProjectName(int projectId, String newName) {
        Project project = projectRepository.findById(projectId);
        if (project != null) {
            project.setName(newName);
            projectRepository.update(project);
            System.out.println("✓ Project name updated to: " + newName);
        }
    }

    public void setProjectDeadline(int projectId, LocalDate deadline) {
        Project project = projectRepository.findById(projectId);
        if (project != null) {
            project.setEndDate(deadline);
            projectRepository.update(project);
            System.out.println("✓ Project deadline set to: " + deadline);
        }
    }

    public void addTaskToProject(int projectId, Task task) {
        Project project = projectRepository.findById(projectId);
        if (project != null) {
            project.addTask(task);
            projectRepository.update(project);
        }
    }

    public void addTeamMember(int projectId, User user) {
        Project project = projectRepository.findById(projectId);
        if (project != null) {
            project.addTeamMember(user);
            projectRepository.update(project);
            System.out.println("✓ Added " + user.getName() + " to project team");
        }
    }

    public Project getProject(int projectId) {
        return projectRepository.findById(projectId);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public void displayProjectInfo(int projectId) {
        Project project = projectRepository.findById(projectId);
        if (project == null) {
            System.out.println("Project not found!");
            return;
        }
        
        System.out.println("\n========== PROJECT INFO ==========");
        System.out.println("ID: " + project.getId());
        System.out.println("Name: " + project.getName());
        System.out.println("Description: " + project.getDescription());
        System.out.println("Start Date: " + project.getStartDate());
        System.out.println("End Date: " + (project.getEndDate() != null ? project.getEndDate() : "Not set"));
        System.out.println("Total Tasks: " + project.getTasks().size());
        System.out.println("Team Members: " + project.getTeamMembers().size());
        System.out.println("==================================\n");
    }
}

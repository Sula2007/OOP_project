package app;

import domain.*;
import repository.*;
import service.*;
import strategy.*;
import observer.*;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║   PROJECT MANAGEMENT SYSTEM - DEMONSTRATION   ║");
        System.out.println("╚════════════════════════════════════════════════╝\n");

        // Initialize repositories
        ProjectRepository projectRepo = new InMemoryProjectRepository();
        TaskRepository taskRepo = new InMemoryTaskRepository();
        UserRepository userRepo = new InMemoryUserRepository();

        // Initialize services
        ProjectService projectService = new ProjectService(projectRepo);
        TaskService taskService = new TaskService(taskRepo);
        UserService userService = new UserService(userRepo);

        // Add observers
        System.out.println("→ Setting up notification system (Observer Pattern)...\n");
        NotificationObserver emailNotifier = new NotificationObserver("Email");
        NotificationObserver slackNotifier = new NotificationObserver("Slack");
        taskService.addObserver(emailNotifier);
        taskService.addObserver(slackNotifier);

        // ==================== CREATE ====================
        System.out.println("\n【 CREATE OPERATIONS 】\n");

        // Create users
        System.out.println("→ Creating users...");
        userService.createUser(1, "Alice Johnson", "alice@company.com", UserRole.MANAGER);
        userService.createUser(2, "Bob Smith", "bob@company.com", UserRole.DEVELOPER);
        userService.createUser(3, "Carol White", "carol@company.com", UserRole.TESTER);

        // Create project
        System.out.println("\n→ Creating project...");
        projectService.createProject(1, "E-Commerce Platform", 
                                    "Modern online shopping platform");
        projectService.setProjectDeadline(1, LocalDate.now().plusMonths(6));

        // Add team members
        System.out.println("\n→ Adding team members to project...");
        projectService.addTeamMember(1, userRepo.findById(1));
        projectService.addTeamMember(1, userRepo.findById(2));
        projectService.addTeamMember(1, userRepo.findById(3));

        // Create tasks
        System.out.println("\n→ Creating tasks...");
        
        Task task1 = new FeatureTask(1, "User Authentication", 
                                     "Implement login system",
                                     TaskPriority.HIGH, "Auth", true);
        taskService.createTask(task1);
        projectService.addTaskToProject(1, task1);

        Task task2 = new FeatureTask(2, "Shopping Cart", 
                                     "Add to cart functionality",
                                     TaskPriority.MEDIUM, "Cart", false);
        taskService.createTask(task2);
        projectService.addTaskToProject(1, task2);

        Task task3 = new BugTask(3, "Login Crash", 
                                "App crashes on invalid credentials",
                                TaskPriority.CRITICAL, "Critical", "Production");
        taskService.createTask(task3);
        projectService.addTaskToProject(1, task3);

        // Create subtasks (Composite Pattern)
        System.out.println("\n→ Creating subtasks (Composite Pattern)...");
        Task subtask1 = new FeatureTask(4, "Database Schema", 
                                       "Design auth database",
                                       TaskPriority.HIGH, "Database", false);
        taskService.addSubtask(1, subtask1);

        // ==================== READ ====================
        System.out.println("\n\n【 READ OPERATIONS 】\n");

        System.out.println("→ Displaying all users:");
        userService.displayAllUsers();

        System.out.println("→ Displaying project information:");
        projectService.displayProjectInfo(1);

        System.out.println("→ Displaying all tasks:");
        taskService.displayAllTasks();

        // ==================== UPDATE ====================
        System.out.println("\n\n【 UPDATE OPERATIONS 】\n");

        // Assign tasks (triggers Observer notifications)
        System.out.println("→ Assigning tasks to users...");
        taskService.assignTask(1, userRepo.findById(2));
        taskService.assignTask(2, userRepo.findById(2));
        taskService.assignTask(3, userRepo.findById(3));

        // Update task status (triggers Observer notifications)
        System.out.println("\n→ Updating task statuses...");
        taskService.updateTaskStatus(1, TaskStatus.IN_PROGRESS);
        taskService.updateTaskStatus(3, TaskStatus.IN_PROGRESS);
        taskService.updateTaskStatus(2, TaskStatus.COMPLETED);

        // Add comments (triggers Observer notifications)
        System.out.println("\n→ Adding comments...");
        User bob = userRepo.findById(2);
        Comment comment1 = new Comment(1, "Started working on authentication", bob);
        taskService.addComment(1, comment1);

        // Update user role
        System.out.println("\n→ Updating user role...");
        userService.updateUserRole(2, UserRole.MANAGER);

        // ==================== STRATEGY PATTERN ====================
        System.out.println("\n\n【 STRATEGY PATTERN - Task Sorting 】\n");

        // Sort by priority
        System.out.println("→ Sorting tasks by priority:");
        TaskSortStrategy priorityStrategy = new PrioritySortStrategy();
        List<Task> sortedByPriority = taskService.getSortedTasks(priorityStrategy);
        for (Task task : sortedByPriority) {
            System.out.println("  " + task);
        }

        // Sort by date
        System.out.println("\n→ Sorting tasks by creation date:");
        TaskSortStrategy dateStrategy = new DateSortStrategy();
        List<Task> sortedByDate = taskService.getSortedTasks(dateStrategy);
        for (Task task : sortedByDate) {
            System.out.println("  " + task);
        }

        // ==================== POLYMORPHISM ====================
        System.out.println("\n\n【 POLYMORPHISM & INHERITANCE 】\n");
        System.out.println("→ Demonstrating polymorphic behavior:");
        System.out.println("  Task #1 Type: " + task1.getTaskType() + 
                         ", Effort Points: " + task1.calculateEffortPoints());
        System.out.println("  Task #3 Type: " + task3.getTaskType() + 
                         ", Effort Points: " + task3.calculateEffortPoints());

        // ==================== DELETE ====================
        System.out.println("\n\n【 DELETE OPERATIONS 】\n");
        System.out.println("→ Deleting a subtask...");
        taskService.deleteTask(4);

        // ==================== SUMMARY ====================
        System.out.println("\n\n╔════════════════════════════════════════════════╗");
        System.out.println("║              DEMONSTRATION SUMMARY             ║");
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.println("║ ✓ CRUD Operations: All demonstrated            ║");
        System.out.println("║ ✓ Repository Pattern: Used for data access     ║");
        System.out.println("║ ✓ Strategy Pattern: Task sorting strategies    ║");
        System.out.println("║ ✓ Observer Pattern: Notification system        ║");
        System.out.println("║ ✓ Composite Pattern: Tasks with subtasks       ║");
        System.out.println("║ ✓ SOLID Principles: All applied                ║");
        System.out.println("╚════════════════════════════════════════════════╝\n");
    }
}

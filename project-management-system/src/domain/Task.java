package domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Task {
    private int id;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private User assignedUser;
    private LocalDate createdDate;
    private LocalDate dueDate;
    private List<Comment> comments;
    private List<Task> subtasks;

    public Task(int id, String title, String description, TaskPriority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = TaskStatus.NEW;
        this.createdDate = LocalDate.now();
        this.comments = new ArrayList<>();
        this.subtasks = new ArrayList<>();
    }

    public abstract String getTaskType();
    public abstract int calculateEffortPoints();

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public TaskStatus getStatus() { return status; }
    public TaskPriority getPriority() { return priority; }
    public User getAssignedUser() { return assignedUser; }
    public LocalDate getCreatedDate() { return createdDate; }
    public LocalDate getDueDate() { return dueDate; }
    public List<Comment> getComments() { return new ArrayList<>(comments); }
    public List<Task> getSubtasks() { return new ArrayList<>(subtasks); }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setStatus(TaskStatus status) { this.status = status; }
    public void setPriority(TaskPriority priority) { this.priority = priority; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    
    public void assignTo(User user) {
        this.assignedUser = user;
        if (user != null) {
            user.assignTask(this);
        }
    }

    public void addComment(Comment comment) {
        comments.add(comment);
    }

    public void addSubtask(Task subtask) {
        subtasks.add(subtask);
    }

    public void removeSubtask(Task subtask) {
        subtasks.remove(subtask);
    }

    @Override
    public String toString() {
        return getTaskType() + "{id=" + id + ", title='" + title + "', status=" + status + 
               ", priority=" + priority + ", assignedTo=" + 
               (assignedUser != null ? assignedUser.getName() : "Unassigned") + "}";
    }
}

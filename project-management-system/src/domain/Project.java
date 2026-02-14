package domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Project {
    private int id;
    private String name;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<Task> tasks;
    private List<User> teamMembers;

    public Project(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.startDate = LocalDate.now();
        this.tasks = new ArrayList<>();
        this.teamMembers = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public List<Task> getTasks() { return new ArrayList<>(tasks); }
    public List<User> getTeamMembers() { return new ArrayList<>(teamMembers); }

    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public void addTask(Task task) {
        if (!tasks.contains(task)) {
            tasks.add(task);
        }
    }

    public void removeTask(Task task) {
        tasks.remove(task);
    }

    public void addTeamMember(User user) {
        if (!teamMembers.contains(user)) {
            teamMembers.add(user);
        }
    }

    public void removeTeamMember(User user) {
        teamMembers.remove(user);
    }

    @Override
    public String toString() {
        return "Project{id=" + id + ", name='" + name + "', tasks=" + tasks.size() + 
               ", team=" + teamMembers.size() + "}";
    }
}

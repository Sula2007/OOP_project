package service;

import domain.*;
import repository.TaskRepository;
import observer.TaskObserver;
import strategy.TaskSortStrategy;
import java.util.ArrayList;
import java.util.List;

public class TaskService {
    private TaskRepository taskRepository;
    private List<TaskObserver> observers = new ArrayList<>();

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void addObserver(TaskObserver observer) {
        observers.add(observer);
    }

    private void notifyStatusChanged(Task task, String oldStatus, String newStatus) {
        for (TaskObserver observer : observers) {
            observer.onTaskStatusChanged(task, oldStatus, newStatus);
        }
    }

    private void notifyTaskAssigned(Task task) {
        for (TaskObserver observer : observers) {
            observer.onTaskAssigned(task);
        }
    }

    private void notifyCommentAdded(Task task, String comment) {
        for (TaskObserver observer : observers) {
            observer.onCommentAdded(task, comment);
        }
    }

    public void createTask(Task task) {
        taskRepository.add(task);
        System.out.println("✓ Task created: " + task.getTitle() + " [" + task.getTaskType() + "]");
    }

    public Task getTask(int taskId) {
        return taskRepository.findById(taskId);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public void updateTaskStatus(int taskId, TaskStatus newStatus) {
        Task task = taskRepository.findById(taskId);
        if (task != null) {
            String oldStatus = task.getStatus().toString();
            task.setStatus(newStatus);
            taskRepository.update(task);
            System.out.println("✓ Task status updated: " + task.getTitle() + " -> " + newStatus);
            notifyStatusChanged(task, oldStatus, newStatus.toString());
        }
    }

    public void assignTask(int taskId, User user) {
        Task task = taskRepository.findById(taskId);
        if (task != null) {
            task.assignTo(user);
            taskRepository.update(task);
            System.out.println("✓ Task assigned: " + task.getTitle() + " -> " + user.getName());
            notifyTaskAssigned(task);
        }
    }

    public void addComment(int taskId, Comment comment) {
        Task task = taskRepository.findById(taskId);
        if (task != null) {
            task.addComment(comment);
            taskRepository.update(task);
            System.out.println("✓ Comment added to task: " + task.getTitle());
            notifyCommentAdded(task, comment.getText());
        }
    }

    public void addSubtask(int parentTaskId, Task subtask) {
        Task parentTask = taskRepository.findById(parentTaskId);
        if (parentTask != null) {
            taskRepository.add(subtask);
            parentTask.addSubtask(subtask);
            taskRepository.update(parentTask);
            System.out.println("✓ Subtask added to: " + parentTask.getTitle());
        }
    }

    public void deleteTask(int taskId) {
        taskRepository.delete(taskId);
        System.out.println("✓ Task deleted");
    }

    public List<Task> getSortedTasks(TaskSortStrategy strategy) {
        List<Task> allTasks = taskRepository.findAll();
        System.out.println("\n→ Applying sorting strategy: " + strategy.getStrategyName());
        return strategy.sort(allTasks);
    }

    public void displayAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        System.out.println("\n========== ALL TASKS ==========");
        if (tasks.isEmpty()) {
            System.out.println("No tasks found");
        } else {
            for (Task task : tasks) {
                System.out.println(task);
            }
        }
        System.out.println("================================\n");
    }
}

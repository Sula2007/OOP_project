package repository;

import domain.Task;
import domain.TaskStatus;
import java.util.List;

public interface TaskRepository {
    void add(Task task);
    Task findById(int id);
    List<Task> findAll();
    List<Task> findByStatus(TaskStatus status);
    void update(Task task);
    void delete(int id);
}

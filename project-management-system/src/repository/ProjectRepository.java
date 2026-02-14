package repository;

import domain.Project;
import java.util.List;

public interface ProjectRepository {
    void add(Project project);
    Project findById(int id);
    List<Project> findAll();
    void update(Project project);
    void delete(int id);
}

package repository;

import domain.Project;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryProjectRepository implements ProjectRepository {
    private Map<Integer, Project> projects = new HashMap<>();

    @Override
    public void add(Project project) {
        projects.put(project.getId(), project);
    }

    @Override
    public Project findById(int id) {
        return projects.get(id);
    }

    @Override
    public List<Project> findAll() {
        return new ArrayList<>(projects.values());
    }

    @Override
    public void update(Project project) {
        projects.put(project.getId(), project);
    }

    @Override
    public void delete(int id) {
        projects.remove(id);
    }
}

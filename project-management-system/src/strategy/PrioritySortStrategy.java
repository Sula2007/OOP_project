package strategy;

import domain.Task;
import domain.TaskPriority;
import java.util.ArrayList;
import java.util.List;

public class PrioritySortStrategy implements TaskSortStrategy {
    
    @Override
    public List<Task> sort(List<Task> tasks) {
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort((t1, t2) -> getPriorityValue(t2.getPriority()) - getPriorityValue(t1.getPriority()));
        return sorted;
    }

    @Override
    public String getStrategyName() {
        return "Priority Sort (High to Low)";
    }

    private int getPriorityValue(TaskPriority priority) {
        switch (priority) {
            case CRITICAL: return 4;
            case HIGH: return 3;
            case MEDIUM: return 2;
            case LOW: return 1;
            default: return 0;
        }
    }
}

package strategy;

import domain.Task;
import java.util.ArrayList;
import java.util.List;

public class DateSortStrategy implements TaskSortStrategy {
    
    @Override
    public List<Task> sort(List<Task> tasks) {
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort((t1, t2) -> t1.getCreatedDate().compareTo(t2.getCreatedDate()));
        return sorted;
    }

    @Override
    public String getStrategyName() {
        return "Date Sort (Oldest First)";
    }
}

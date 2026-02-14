package observer;

import domain.Task;

public interface TaskObserver {
    void onTaskStatusChanged(Task task, String oldStatus, String newStatus);
    void onTaskAssigned(Task task);
    void onCommentAdded(Task task, String comment);
}

package observer;

import domain.Task;

public class NotificationObserver implements TaskObserver {
    private String observerName;

    public NotificationObserver(String observerName) {
        this.observerName = observerName;
    }

    @Override
    public void onTaskStatusChanged(Task task, String oldStatus, String newStatus) {
        System.out.println("[" + observerName + " NOTIFICATION] Task #" + task.getId() + 
                         " '" + task.getTitle() + "' status changed: " + 
                         oldStatus + " -> " + newStatus);
    }

    @Override
    public void onTaskAssigned(Task task) {
        System.out.println("[" + observerName + " NOTIFICATION] Task #" + task.getId() + 
                         " '" + task.getTitle() + "' assigned to: " + 
                         task.getAssignedUser().getName());
    }

    @Override
    public void onCommentAdded(Task task, String comment) {
        System.out.println("[" + observerName + " NOTIFICATION] New comment on Task #" + 
                         task.getId() + ": " + comment);
    }
}

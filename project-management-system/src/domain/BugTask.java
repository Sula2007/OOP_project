package domain;

public class BugTask extends Task {
    private String severity;
    private String environment;

    public BugTask(int id, String title, String description, TaskPriority priority, 
                   String severity, String environment) {
        super(id, title, description, priority);
        this.severity = severity;
        this.environment = environment;
    }

    @Override
    public String getTaskType() {
        return "BUG";
    }

    @Override
    public int calculateEffortPoints() {
        int basePoints = 5;
        if ("Critical".equals(severity)) basePoints += 5;
        if ("High".equals(severity)) basePoints += 3;
        return basePoints;
    }

    public String getSeverity() { return severity; }
    public String getEnvironment() { return environment; }

    @Override
    public String toString() {
        return super.toString() + " [Severity: " + severity + "]";
    }
}

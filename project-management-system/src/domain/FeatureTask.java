package domain;

public class FeatureTask extends Task {
    private String module;
    private boolean requiresDesign;

    public FeatureTask(int id, String title, String description, TaskPriority priority,
                      String module, boolean requiresDesign) {
        super(id, title, description, priority);
        this.module = module;
        this.requiresDesign = requiresDesign;
    }

    @Override
    public String getTaskType() {
        return "FEATURE";
    }

    @Override
    public int calculateEffortPoints() {
        int basePoints = 8;
        if (requiresDesign) basePoints += 5;
        if (getPriority() == TaskPriority.HIGH) basePoints += 2;
        return basePoints;
    }

    public String getModule() { return module; }
    public boolean requiresDesign() { return requiresDesign; }

    @Override
    public String toString() {
        return super.toString() + " [Module: " + module + "]";
    }
}

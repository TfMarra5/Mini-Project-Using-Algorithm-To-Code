public class Task {

    private String description;
    private String dueDate;
    private boolean completed;

    public Task(String description, String dueDate) {
        this.description = description;
        this.dueDate = dueDate;
        completed = false;
    }

    public void markCompleted() {
        completed = true;
    }

    public String getDescription() {
        return description;
    }

    public String getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public String toString() {
        String s;
        if (completed) {
            s = "[COMPLETED] ";
        } else {
            s = "[PENDING] ";
        }
        return s + description + " (Due on: " + dueDate + ")";
    }
}

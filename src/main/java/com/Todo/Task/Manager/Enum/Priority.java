package com.Todo.Task.Manager.Enum;


public enum Priority {
    LOW("Low Priority"),
    MEDIUM("Medium Priority"),
    HIGH("High Priority"),
    URGENT("Urgent Priority");

    private final String description;


    Priority(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}

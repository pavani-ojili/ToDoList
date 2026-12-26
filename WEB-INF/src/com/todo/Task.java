package com.todo;

// Represents one row of the tasks table
public class Task {
    int id;
    String name;
    String status;

    public Task(int id, String name, String status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }

    // Converts the task to JSON, which JavaScript can read
    public String toJson() {
        String safeName = name.replace("\\", "\\\\").replace("\"", "\\\"");

        return "{\"id\":" + id
                + ",\"name\":\"" + safeName
                + "\",\"status\":\"" + status + "\"}";
    }
}
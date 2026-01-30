package com.in28minutes.springboot.myfirstwebapp.todo;

import jakarta.validation.constraints.Size;

import java.time.LocalDate;

// Database(MySQL)
// Static List of todos => Database(h2 , MySQL)
public class ToDo {
    private int id;
    private String username;
    @Size(min = 10 , message = "Enter at least 10 characters")
    private String description;
    private LocalDate date;
    private boolean done;

    public ToDo(int id, String username, String description, LocalDate date, boolean done) {
        super();
        this.id = id;
        this.username = username;
        this.description = description;
        this.date = date;
        this.done = done;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    @Override
    public String toString() {
        return "ToDo{" + "id=" + id + ", username='" + username + '\'' + ", date=" + date + ", done=" + done + '}';
    }
}

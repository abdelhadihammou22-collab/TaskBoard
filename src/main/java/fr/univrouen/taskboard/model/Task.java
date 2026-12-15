package fr.univrouen.taskboard.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Task implements Serializable {
    private static final long serialVersionUID = 1L;

    // États possibles d'une tâche.
    public enum Status {
        TODO, DOING, DONE
    }

    private int id;
    private String name;
    private String description;
    private Status status;
    private LocalDate dueDate;

    // Une nouvelle tâche est à faire par défaut.
    public Task() {
        this.status = Status.TODO;
    }

    public Task(int id, String name, String description, Status status, LocalDate dueDate) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
        this.dueDate = dueDate;
    }

    // Vérifie si la tâche est en retard.
    public boolean isOverdue() {
        return dueDate != null && status != Status.DONE && dueDate.isBefore(LocalDate.now());
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}
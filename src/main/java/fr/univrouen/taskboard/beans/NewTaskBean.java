package fr.univrouen.taskboard.beans;

import fr.univrouen.taskboard.model.Task;
import fr.univrouen.taskboard.model.TaskRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Named
@RequestScoped
public class NewTaskBean {

    @Inject
    private TaskRepository repository;

    @NotBlank(message = "Le nom est obligatoire.")
    @Size(min = 2, max = 100, message = "Le nom doit contenir entre 2 et 100 caractères.")
    private String name;

    @NotBlank(message = "La description est obligatoire.")
    @Size(min = 5, max = 500, message = "La description doit contenir entre 5 et 500 caractères.")
    private String description;

    @NotNull(message = "Le statut est obligatoire.")
    private Task.Status status = Task.Status.TODO;

    @NotNull(message = "La date d'échéance est obligatoire.")
    private LocalDate dueDate;

    // Ajoute la nouvelle tâche puis retourne à la liste.
    public String create() {
        repository.add(name.trim(), description.trim(), status, dueDate);
        return "tasks?faces-redirect=true";
    }

    // Annule la création et retourne à la liste.
    public String cancel() {
        return "tasks?faces-redirect=true";
    }

    public Task.Status[] getStatuses() {
        return Task.Status.values();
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

    public Task.Status getStatus() {
        return status;
    }

    public void setStatus(Task.Status status) {
        this.status = status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}
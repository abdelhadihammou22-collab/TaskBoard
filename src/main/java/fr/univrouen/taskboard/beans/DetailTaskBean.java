package fr.univrouen.taskboard.beans;

import fr.univrouen.taskboard.model.Task;
import fr.univrouen.taskboard.model.TaskRepository;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDate;

@Named
@ViewScoped
public class DetailTaskBean implements Serializable {
    private static final long serialVersionUID = 1L;

    @Inject
    private TaskRepository repository;

    private Integer id;
    private boolean found = false;

    @NotBlank(message = "Le nom est obligatoire.")
    @Size(min = 2, max = 100, message = "Le nom doit contenir entre 2 et 100 caractères.")
    private String name;

    @NotBlank(message = "La description est obligatoire.")
    @Size(min = 5, max = 500, message = "La description doit contenir entre 5 et 500 caractères.")
    private String description;

    @NotNull(message = "Le statut est obligatoire.")
    private Task.Status status;

    @NotNull(message = "La date d'échéance est obligatoire.")
    private LocalDate dueDate;

    // Charge la tâche depuis l'identifiant reçu dans l'URL.
    public void onload() {
        if (id == null) {
            found = false;
            addGlobalError("Identifiant de tâche manquant dans l'URL.");
            return;
        }
        Task task = repository.findById(id);
        if (task == null) {
            found = false;
            addGlobalError("La tâche #" + id + " n'existe pas.");
        } else {
            found = true;
            this.name = task.getName();
            this.description = task.getDescription();
            this.status = task.getStatus();
            this.dueDate = task.getDueDate();
        }
    }

    // Enregistre les modifications puis retourne à la liste.
    public String update() {
        if (!found || id == null) {
            addGlobalError("Impossible de modifier : tâche introuvable.");
            return null;
        }
        Task updated = new Task(id, name.trim(), description.trim(), status, dueDate);
        repository.update(updated);
        return "tasks?faces-redirect=true";
    }

    // Supprime la tâche puis retourne à la liste.
    public String delete() {
        if (found && id != null) {
            repository.delete(id);
        }
        return "tasks?faces-redirect=true";
    }

    // Annule l'action et retourne à la liste.
    public String cancel() {
        return "tasks?faces-redirect=true";
    }

    private void addGlobalError(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, msg, null));
    }

    public Task.Status[] getStatuses() {
        return Task.Status.values();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public boolean isFound() {
        return found;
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
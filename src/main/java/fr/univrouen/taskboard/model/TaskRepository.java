package fr.univrouen.taskboard.model;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.ServletContext;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@ApplicationScoped
public class TaskRepository implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final Map<Integer, Task> tasks = new LinkedHashMap<>();
    private int nextId = 1;
    private String storageFilePath;

    // Charge les tâches enregistrées au démarrage.
    @PostConstruct
    public void init() {
        FacesContext facesContext = FacesContext.getCurrentInstance();
        if (facesContext == null) {
            return;
        }
        ServletContext servletContext = (ServletContext) facesContext.getExternalContext().getContext();
        this.storageFilePath = servletContext.getRealPath("/WEB-INF/tasks.txt");

        if (storageFilePath == null) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(storageFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",", 5);
                if (parts.length >= 4) {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String description = parts[2].trim();
                    Task.Status status = Task.Status.valueOf(parts[3].trim());
                    LocalDate dueDate = (parts.length == 5 && !parts[4].trim().isEmpty())
                            ? LocalDate.parse(parts[4].trim(), DATE_FORMAT)
                            : null;

                    tasks.put(id, new Task(id, name, description, status, dueDate));
                    if (id >= nextId) {
                        nextId = id + 1;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Sauvegarde toutes les tâches lors de l'arrêt de l'application.
    @PreDestroy
    public synchronized void saveOnShutdown() {
        if (storageFilePath == null) {
            return;
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(storageFilePath, false))) {
            for (Task task : tasks.values()) {
                String cleanName = task.getName().replace(",", " ");
                String cleanDesc = task.getDescription().replace(",", " ").replace("\n", " ");
                String dateStr = (task.getDueDate() != null) ? task.getDueDate().format(DATE_FORMAT) : "";

                writer.write(task.getId() + "," + cleanName + "," + cleanDesc + "," + task.getStatus() + "," + dateStr);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Recherche les tâches selon leur état.
    public synchronized List<Task> findByStatus(Task.Status status) {
        return tasks.values().stream()
                .filter(t -> t.getStatus() == status)
                .sorted(Comparator.comparingInt(Task::getId))
                .collect(Collectors.toList());
    }

    public synchronized Task findById(int id) {
        return tasks.get(id);
    }

    // Ajoute une nouvelle tâche avec un identifiant unique.
    public synchronized Task add(String name, String description, Task.Status status, LocalDate dueDate) {
        Task task = new Task(nextId++, name, description, status, dueDate);
        tasks.put(task.getId(), task);
        return task;
    }

    // Modifie les informations d'une tâche existante.
    public synchronized boolean update(Task updatedTask) {
        if (updatedTask == null || !tasks.containsKey(updatedTask.getId())) {
            return false;
        }
        Task existing = tasks.get(updatedTask.getId());
        existing.setName(updatedTask.getName());
        existing.setDescription(updatedTask.getDescription());
        existing.setStatus(updatedTask.getStatus());
        existing.setDueDate(updatedTask.getDueDate());
        return true;
    }

    // Supprime une tâche grâce à son identifiant.
    public synchronized boolean delete(int id) {
        return tasks.remove(id) != null;
    }

    public synchronized List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }
}
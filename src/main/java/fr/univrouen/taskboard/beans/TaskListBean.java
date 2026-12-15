package fr.univrouen.taskboard.beans;

import fr.univrouen.taskboard.model.Task;
import fr.univrouen.taskboard.model.TaskRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.util.List;

@Named
@RequestScoped
public class TaskListBean {

    @Inject
    private TaskRepository repository;

    // Retourne les tâches classées selon leur état.
    public List<Task> getTodoTasks() {
        return repository.findByStatus(Task.Status.TODO);
    }

    public List<Task> getDoingTasks() {
        return repository.findByStatus(Task.Status.DOING);
    }

    public List<Task> getDoneTasks() {
        return repository.findByStatus(Task.Status.DONE);
    }
}
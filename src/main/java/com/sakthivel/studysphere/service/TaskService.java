
package com.sakthivel.studysphere.service;

import com.sakthivel.studysphere.model.Task;
import com.sakthivel.studysphere.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Comparator;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    // Constructor injection
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Add or update a task
    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    // Retrieve all tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Find a task using its ID
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    // Delete a task
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    // Count all tasks
    public long getTaskCount() {
        return taskRepository.count();
    }

    // Count completed tasks
    public long getCompletedTaskCount() {
        return taskRepository.countByStatus("COMPLETED");
    }

    // Count pending tasks
    public long getPendingTaskCount() {
        return taskRepository.countByStatus("PENDING");
    }

    // Count tasks in progress
    public long getInProgressTaskCount() {
        return taskRepository.countByStatus("IN_PROGRESS");
    }

    // Search, filter and sort tasks
    public List<Task> getFilteredTasks(
            String keyword,
            String status,
            String sortBy) {

        // Copy database records into an ArrayList
        List<Task> tasks =
                new ArrayList<>(taskRepository.findAll());

        // SEARCH: By title or description
        if (keyword != null && !keyword.isBlank()) {

            String search = keyword.trim().toLowerCase();

            tasks.removeIf(task -> {

                String title = task.getTitle() == null
                        ? "" : task.getTitle().toLowerCase();

                String description = task.getDescription() == null
                        ? "" : task.getDescription().toLowerCase();

                return !title.contains(search)
                        && !description.contains(search);
            });
        }

        // FILTER: By task status
        if (status != null && !status.isBlank()
                && !"ALL".equalsIgnoreCase(status)) {

            tasks.removeIf(task ->
                    task.getStatus() == null
                            || !task.getStatus().equalsIgnoreCase(status));
        }

        // SORT: According to selected option
        if ("priority".equalsIgnoreCase(sortBy)) {

            tasks.sort(
                    Comparator.comparingInt(
                            (Task task) -> priorityRank(task.getPriority())
                    )
            );

        } else if ("deadline".equalsIgnoreCase(sortBy)) {

            tasks.sort(
                    Comparator.comparing(
                            Task::getDueDate,
                            Comparator.nullsLast(Comparator.naturalOrder())
                    )
            );

        } else if ("title".equalsIgnoreCase(sortBy)) {

            tasks.sort(
                    Comparator.comparing(
                            Task::getTitle,
                            Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
                    )
            );
        }

        return tasks;
    }

    // Define priority order: HIGH, MEDIUM, LOW
    private int priorityRank(String priority) {

        if ("HIGH".equalsIgnoreCase(priority)) {
            return 1;
        }

        if ("MEDIUM".equalsIgnoreCase(priority)) {
            return 2;
        }

        if ("LOW".equalsIgnoreCase(priority)) {
            return 3;
        }

        return 4;
    }


}

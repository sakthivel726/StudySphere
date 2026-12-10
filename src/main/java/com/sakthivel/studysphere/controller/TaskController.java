
package com.sakthivel.studysphere.controller;

import com.sakthivel.studysphere.model.Task;
import com.sakthivel.studysphere.service.TaskService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Display all tasks

    @GetMapping("/tasks")
    public String showTasks(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "ALL") String status,
            @RequestParam(defaultValue = "") String sortBy,
            Model model) {

        model.addAttribute(
                "tasks",
                taskService.getFilteredTasks(keyword, status, sortBy)
        );

        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("selectedSort", sortBy);

        return "tasks";
    }


    // Display the new task form
    @GetMapping("/tasks/new")
    public String showTaskForm(Model model) {
        model.addAttribute("task", new Task());
        return "task-form";
    }


    // Display an existing task for editing
    @GetMapping("/tasks/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {

        Task task = taskService.getTaskById(id).orElse(null);

        if (task == null) {
            return "redirect:/tasks";
        }

        model.addAttribute("task", task);

        return "task-form";
    }


    // Save a new task
    @PostMapping("/tasks")
    public String saveTask(@ModelAttribute Task task) {

        if (task.getStatus() == null ||
                task.getStatus().isBlank()) {
            task.setStatus("PENDING");
        }

        taskService.saveTask(task);

        return "redirect:/tasks";
    }

    // Delete a task
    @PostMapping("/tasks/delete/{id}")
    public String deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);

        return "redirect:/tasks";
    }

    // Update an existing task
    @PostMapping("/tasks/update")
    public String updateTask(@ModelAttribute Task task) {

        taskService.saveTask(task);

        return "redirect:/tasks";
    }

}



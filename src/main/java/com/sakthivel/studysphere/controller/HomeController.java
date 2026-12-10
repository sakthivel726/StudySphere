
package com.sakthivel.studysphere.controller;

import com.sakthivel.studysphere.model.Task;
import com.sakthivel.studysphere.service.TaskService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final TaskService taskService;

    // Constructor injection
    public HomeController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String home(Model model) {

        // Retrieve actual tasks from the database
        List<Task> tasks = taskService.getAllTasks();

        // Calculate task statistics
        long totalTasks = taskService.getTaskCount();

        long completedTasks =
                taskService.getCompletedTaskCount();

        long pendingTasks =
                taskService.getPendingTaskCount();

        long inProgressTasks =
                taskService.getInProgressTaskCount();

        // Calculate completion percentage
        long completionPercentage = 0;

        if (totalTasks > 0) {
            completionPercentage =
                    Math.round((completedTasks * 100.0) / totalTasks);
        }

        // Send information to the dashboard
        model.addAttribute("appName", "StudySphere");

        model.addAttribute(
                "tagline",
                "Learn Together. Work Smarter. Grow Together."
        );

        model.addAttribute("totalTasks", totalTasks);
        model.addAttribute("completedTasks", completedTasks);
        model.addAttribute("pendingTasks", pendingTasks);
        model.addAttribute("inProgressTasks", inProgressTasks);

        model.addAttribute(
                "completionPercentage",
                completionPercentage
        );

        model.addAttribute("recentTasks", tasks);

        return "dashboard";
    }
}

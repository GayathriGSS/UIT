package com.example.task_manager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.task_manager.model.Task;
import com.example.task_manager.service.TaskService;

@Controller
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/tasks")
    public String viewTasks(Model model) {

        List<Task> tasks = taskService.getAllTasks();
        model.addAttribute("tasks", tasks);

        return "task-list";
    }

    @GetMapping("/addTask")
    public String addTaskPage(Model model) {

        model.addAttribute("task", new Task());
        return "task-form";
    }

    @PostMapping("/saveTask")
    public String saveTask(@ModelAttribute Task task) {

        taskService.saveTask(task);
        return "redirect:/tasks";
    }

    @GetMapping("/editTask/{id}")
    public String editTask(@PathVariable Long id, Model model) {

        Task task = taskService.getTaskById(id);
        model.addAttribute("task", task);

        return "task-form";
    }

    @GetMapping("/deleteTask/{id}")
    public String deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);
        return "redirect:/tasks";
    }
}


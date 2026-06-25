package com.jiraexample.loopscript.controller;

import com.jiraexample.loopscript.domain.Priority;
import com.jiraexample.loopscript.domain.Task;
import com.jiraexample.loopscript.repository.TaskRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @GetMapping("/")
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        model.addAttribute("priorities", Priority.values());
        return "tasks";
    }

    @PostMapping("/tasks/{id}/priority")
    public String updatePriority(@PathVariable Long id, @RequestParam Priority priority) {
        Task task = taskRepository.findById(id).orElseThrow();
        task.setPriority(priority);
        taskRepository.save(task);
        return "redirect:/";
    }
}

package com.session05.demo.controller;

import com.session05.demo.model.TaskItem;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TaskController {
    private List<TaskItem> tasks = new ArrayList<>();

    public TaskController() {
        TaskItem t1 = new TaskItem();
        t1.setId("1");
        t1.setTitle("Learn Spring MVC");
        t1.setDeadline(LocalDate.now().plusDays(2));
        t1.setPriority("HIGH");

        TaskItem t2 = new TaskItem();
        t2.setId("2");
        t2.setTitle("Do homework Java");
        t2.setDeadline(LocalDate.now().plusDays(3));
        t2.setPriority("MEDIUM");

        tasks.add(t1);
        tasks.add(t2);
    }

    @GetMapping("/tasks")
    public String listTasks(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }

    @GetMapping("/tasks/new")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    @PostMapping("/tasks")
    public String saveTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "task-form";
        }
        tasks.add(taskItem);
        return "redirect:/tasks";
    }
}
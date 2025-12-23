package com.techtasks.backend;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TaskController {

    private final List<Task> tasks = new ArrayList<>();

    public TaskController() {
        tasks.add(new Task(1L, "Nauczyć się Springa", "Zrobić projekt pod rekrutacje", "IN_PROGRESS"));
        tasks.add(new Task(2L, "Ogarnąć Frontend", "React + Next + Tailwind", "TODO"));
        tasks.add(new Task(3L, "Dostać pracę", "Rozwijać się w IT", "URGENT"));
    }

    @GetMapping("/tasks")
    public List<Task> getTasks() {
        return tasks;
    }

    @PostMapping("/tasks")
    public Task addTask(@RequestBody Task task) {
        // nadaj ID kolejnemu taskowi
        long newId = tasks.size() + 1;
        Task newTask = new Task(newId, task.getTitle(), task.getDescription(), task.getStatus());
        tasks.add(newTask);
        return newTask;
    }

@PutMapping("/tasks/{id}")
public Task updateTask(@PathVariable Long id, @RequestBody Task updatedTask) {
    for (Task task : tasks) {
        if (task.getId().equals(id)) {
            // "Aktualizacja" przez stworzenie nowego obiektu
            Task newTask = new Task(
                    task.getId(),
                    updatedTask.getTitle(),
                    updatedTask.getDescription(),
                    updatedTask.getStatus()
            );
            tasks.set(tasks.indexOf(task), newTask);
            return newTask;
        }
    }
    // Na razie jak nie znajdziemy id, rzucamy prosty wyjątek
    throw new RuntimeException("Task o id " + id + " nie istnieje");
}
@DeleteMapping("/tasks/{id}")
public void deleteTask(@PathVariable Long id) {
    tasks.removeIf(task -> task.getId().equals(id));
}}



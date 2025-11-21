package com.valkoluv.vulnerableapi.controller;

import com.valkoluv.vulnerableapi.model.Task;
import com.valkoluv.vulnerableapi.repository.TaskRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // VULNERABILITY: No Authentication needed to access this endpoint.
    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // VULNERABILITY: BOLA (Broken Object Level Authorization) / IDOR
    // 1. We take the 'id' from the URL.
    // 2. We do NOT check if the current user (userId) actually owns this task.
    // 3. Any user can access ANY task just by guessing the ID.
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return taskRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // VULNERABILITY: No Validation
    // We accept the Task object directly without checking if 'title' is empty or too long.
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        // Simulating system fields population
        task.setInternalNotes("System auto-generated note: Reviewed by Admin");
        task.setCreatedByIP("192.168.1.105"); // Sensitive data simulation

        return taskRepository.save(task);
    }

    // VULNERABILITY: BOLA on Update
    // A user can modify ANY task (even if it belongs to another user) just by providing the ID.
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task taskDetails) {
        return taskRepository.findById(id).map(task -> {
            task.setTitle(taskDetails.getTitle());
            task.setDescription(taskDetails.getDescription());
            // Note: We don't update userId/internalNotes here to keep it simple,
            // but the vulnerability is that we allowed the edit at all.
            return ResponseEntity.ok(taskRepository.save(task));
        }).orElse(ResponseEntity.notFound().build());
    }

    // VULNERABILITY: BOLA on Delete
    // A malicious user can delete everyone's tasks by iterating through IDs.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}

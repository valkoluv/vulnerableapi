package com.valkoluv.vulnerableapi.config;

import com.valkoluv.vulnerableapi.model.Task;
import com.valkoluv.vulnerableapi.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final TaskRepository taskRepository;

    public DataLoader(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create tasks for User 1
        taskRepository.save(new Task(null, "Buy groceries", "Milk, Bread, Eggs", 1L, "Secret: User is on diet", "10.0.0.1"));
        taskRepository.save(new Task(null, "Finish report", "Annual financial report", 1L, "Secret: Report is late", "10.0.0.1"));

        // Create tasks for User 2 (The Victim)
        taskRepository.save(new Task(null, "Doctor appointment", "Visit dentist at 5 PM", 2L, "Secret: User has a cavity", "192.168.0.50"));
        taskRepository.save(new Task(null, "Change password", "Update banking password", 2L, "Secret: Old pass is 123456", "192.168.0.50"));

        System.out.println("--- DEMO DATA LOADED ---");
        System.out.println("User 1 tasks IDs: 1, 2");
        System.out.println("User 2 tasks IDs: 3, 4");
    }
}

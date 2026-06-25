package com.jiraexample.loopscript;

import com.jiraexample.loopscript.domain.Priority;
import com.jiraexample.loopscript.domain.Task;
import com.jiraexample.loopscript.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final TaskRepository taskRepository;

    public DataLoader(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public void run(String... args) {
        if (taskRepository.count() == 0) {
            Task t1 = new Task();
            t1.setTitle("Fix login bug");
            t1.setDescription("Users unable to log in with SSO credentials");
            t1.setPriority(Priority.HIGH);

            Task t2 = new Task();
            t2.setTitle("Update documentation");
            t2.setDescription("Add API usage examples to the README");
            t2.setPriority(Priority.MEDIUM);

            Task t3 = new Task();
            t3.setTitle("Refactor config module");
            t3.setDescription("Clean up legacy config parsing code");
            t3.setPriority(Priority.LOW);

            taskRepository.save(t1);
            taskRepository.save(t2);
            taskRepository.save(t3);
        }
    }
}

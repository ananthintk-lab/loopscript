package com.jiraexample.loopscript.repository;

import com.jiraexample.loopscript.domain.Priority;
import com.jiraexample.loopscript.domain.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByPriority(Priority priority);
}

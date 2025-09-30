package com.Todo.Task.Manager.Repository;


import com.Todo.Task.Manager.Entities.Task;
import com.Todo.Task.Manager.Enum.Priority;
import com.Todo.Task.Manager.Enum.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {


    List<Task> findByStatus(TaskStatus status);

    List<Task> findByPriority(Priority priority);

    List<Task> findByStatusAndPriority(TaskStatus status, Priority priority);


    List<Task> findByTitleContainingIgnoreCase(String keyword);


    List<Task> findByDueDateBefore(LocalDateTime date);


    @Query("SELECT t FROM Task t WHERE t.status = :status ORDER BY t.priority DESC, t.createdAt ASC")
    List<Task> findTasksByStatusOrderedByPriorityAndDate(@Param("status") TaskStatus status);

    long countByStatus(TaskStatus status);


    @Query("SELECT t FROM Task t WHERE t.dueDate < :now AND t.status != 'COMPLETED'")
    List<Task> findOverdueTasks(@Param("now") LocalDateTime now);
}
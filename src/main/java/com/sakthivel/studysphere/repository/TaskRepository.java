
package com.sakthivel.studysphere.repository;

import com.sakthivel.studysphere.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // Count tasks based on their status
    long countByStatus(String status);

}

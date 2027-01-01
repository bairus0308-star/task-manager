package app;

import org.springframework.data.jpa.repository.JpaRepository;

// Spring writes the database code for this interface
public interface TaskRepository extends JpaRepository<Task, Long> {
}

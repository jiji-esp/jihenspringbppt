package tn.esprit.jihenbenfredj1.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.jihenbenfredj1.entities.Course;
import tn.esprit.jihenbenfredj1.entities.Instructor;

public interface CourseRepository extends JpaRepository<Course, Long> {
}

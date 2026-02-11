package tn.esprit.jihenbenfredj1.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.jihenbenfredj1.entities.Instructor;
import tn.esprit.jihenbenfredj1.entities.Piste;

public interface  InstructorRepository extends JpaRepository<Instructor, Long> {
}

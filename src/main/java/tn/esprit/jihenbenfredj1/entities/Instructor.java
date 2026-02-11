package tn.esprit.jihenbenfredj1.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numInstructor ;
    private String firstName ;
    private String lastName ;
    private LocalDate dateOfHire;
    @OneToMany(mappedBy = "instructor")
    private List<Course> courses;
}

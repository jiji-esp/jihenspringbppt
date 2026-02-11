package tn.esprit.jihenbenfredj1.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long numCourse;
    private int level ;
    @Enumerated(EnumType.STRING)
    private TypeCourse typeCourse;
    @Enumerated(EnumType.STRING)
    private Support support ;
    private  Float price ;
    int timeSlot;
    @OneToMany(mappedBy = "course")
    private List<Registration> registrations;

    @ManyToOne
    private Instructor instructor;
}

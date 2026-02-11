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
public class Skier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numSkier ;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String City ;
    @OneToMany(mappedBy = "skier")
    private List<Registration> registrations;

    @OneToMany(mappedBy = "skier")
    private List<Subscription> subscriptions;
}

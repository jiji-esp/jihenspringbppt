package tn.esprit.jihenbenfredj1.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Subscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long numSub ;
    private LocalDate startDate ;
    private localDate endDate ;
    private Float price ;
    @Enumerated(EnumType.STRING)

    private TypeSubscription typeSub ;

    @ManyToOne
    private Skier skier;
}

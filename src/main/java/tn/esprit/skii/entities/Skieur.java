package tn.esprit.skii.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Skieur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numSkieur;

    private String nomS;

    private String prenomS;

    private LocalDate dateNaissance;

    private String ville;

    @OneToOne
    private Abonnement abonnement;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "skieur")
    private Set<Inscription> inscriptionSet;

    @ManyToMany(cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<Piste> pisteSet;
}

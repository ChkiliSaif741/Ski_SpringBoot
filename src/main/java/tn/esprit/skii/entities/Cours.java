package tn.esprit.skii.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Cours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numCours;

    private int niveau;

    private TypeCours typeCours;

    private Support support;

    private Float prix;

    private int creneau;

    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "cours")
    private Set<Inscription> inscriptionSet;
}

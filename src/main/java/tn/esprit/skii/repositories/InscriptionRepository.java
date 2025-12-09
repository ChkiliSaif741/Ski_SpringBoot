package tn.esprit.skii.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.skii.entities.Inscription;

public interface InscriptionRepository extends JpaRepository<Inscription, Long> {
}

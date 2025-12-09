package tn.esprit.skii.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.skii.entities.Skieur;

public interface SkieurRepository extends JpaRepository<Skieur, Long> {
}

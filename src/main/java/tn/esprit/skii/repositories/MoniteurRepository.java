package tn.esprit.skii.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.skii.entities.Moniteur;

public interface MoniteurRepository extends JpaRepository<Moniteur, Long> {
}

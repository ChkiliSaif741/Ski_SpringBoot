package tn.esprit.skii.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.skii.entities.Abonnement;

public interface AbonnementRepository extends JpaRepository<Abonnement, Long> {
}

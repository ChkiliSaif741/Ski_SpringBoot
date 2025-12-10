package tn.esprit.skii.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.skii.entities.Abonnement;
import tn.esprit.skii.entities.Skieur;
import tn.esprit.skii.entities.TypeAbonnement;

import java.util.List;

public interface SkieurRepository extends JpaRepository<Skieur, Long> {
    @Query("SELECT s from Skieur s where s.abonnement.typeAbon=:typeAbonnement")
    public List<Skieur> retrieveSkiersBySubscriptionType(@Param("typeAbonnement") TypeAbonnement typeAbonnement);

    Skieur findByAbonnement(Abonnement abonnement);
}

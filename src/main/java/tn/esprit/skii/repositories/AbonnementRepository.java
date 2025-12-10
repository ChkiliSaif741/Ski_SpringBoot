package tn.esprit.skii.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.skii.entities.Abonnement;
import tn.esprit.skii.entities.TypeAbonnement;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface AbonnementRepository extends JpaRepository<Abonnement, Long> {
    @Query("select a from Abonnement a where a.typeAbon=:type order by a.dateDebut")
    Set<Abonnement> getSubscriptionByType(@Param("type") TypeAbonnement type);

    @Query("select a from Abonnement a where a.dateDebut>=:startDate and a.dateDebut<=:endDate")
    List<Abonnement> retrieveSubscriptionsByDates(@Param("startDate") LocalDate startDate,@Param("endDate") LocalDate endDate);

    @Query("SELECT a FROM Abonnement a WHERE a.dateFin >= :date")
    List<Abonnement> findActiveSubscriptions(@Param("date")  LocalDate date);
}

package tn.esprit.skii.services;

import org.springframework.data.repository.query.Param;
import tn.esprit.skii.entities.Abonnement;
import tn.esprit.skii.entities.TypeAbonnement;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface IAbonnementService {
    Abonnement addAbonnement(Abonnement abonnement);
    Abonnement updateAbonnement(Abonnement abonnement);
    void deleteAbonnementById(Long id);
    Abonnement findAbonnementById(Long id);
    List<Abonnement> findAllAbonnements();
    Set<Abonnement> getSubscriptionByType(TypeAbonnement type);
    List<Abonnement> retrieveSubscriptionsByDates(LocalDate startDate, LocalDate endDate);
}

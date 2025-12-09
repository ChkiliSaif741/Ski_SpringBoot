package tn.esprit.skii.services;

import tn.esprit.skii.entities.Abonnement;

import java.util.List;

public interface IAbonnementService {
    Abonnement addAbonnement(Abonnement abonnement);
    Abonnement updateAbonnement(Abonnement abonnement);
    void deleteAbonnementById(Long id);
    Abonnement findAbonnementById(Long id);
    List<Abonnement> findAllAbonnements();
}

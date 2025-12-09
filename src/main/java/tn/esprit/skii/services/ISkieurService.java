package tn.esprit.skii.services;

import tn.esprit.skii.entities.Skieur;
import tn.esprit.skii.entities.TypeAbonnement;

import java.util.List;

public interface ISkieurService {
    Skieur addSkieur(Skieur skieur);
    Skieur updateSkieur(Skieur skieur);
    void deleteSkieurById(Long id);
    Skieur findSkieurById(Long id);
    List<Skieur> findAllSkieurs();
    Skieur assignSkierToPiste(Long numSkieur, Long numPiste);
    Skieur addSkierAndAssignToCourse(Skieur skieur, Long numCours);
    //List<Skieur> retrieveSkiersBySubscriptionType(TypeAbonnement typeAbonnement);
}

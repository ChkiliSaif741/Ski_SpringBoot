package tn.esprit.skii.services;

import tn.esprit.skii.entities.Inscription;

import java.util.List;

public interface IInscriptionService {
    Inscription addInscription(Inscription inscription);
    Inscription updateInscription(Inscription inscription);
    void deleteInscriptionById(Long id);
    Inscription findInscriptionById(Long id);
    List<Inscription> findAllInscriptions();
    Inscription addRegistrationAndAssignToSkier(Inscription inscription, Long numSkieur);
    Inscription assignRegistrationToCourse(Long numInscription, Long numCours);
    Inscription addRegistrationAndAssignToSkierAndCourse(Inscription inscription, Long numSkieur, Long numCours);
}

package tn.esprit.skii.services;

import tn.esprit.skii.entities.Moniteur;
import tn.esprit.skii.entities.Support;

import java.util.List;

public interface IMoniteurService {
    Moniteur addMoniteur(Moniteur moniteur);
    Moniteur updateMoniteur(Moniteur moniteur);
    void deleteMoniteurById(Long id);
    Moniteur findMoniteurById(Long id);
    List<Moniteur> findAllMoniteurs();
    Moniteur addInstructorAndAssignToCourse(Moniteur moniteur, Long numCours);
    List<Integer> numWeeksCourseOfInstructorBySupport(Long numInstructor, Support support);
}

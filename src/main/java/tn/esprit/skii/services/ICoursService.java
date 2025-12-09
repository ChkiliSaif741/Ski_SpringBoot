package tn.esprit.skii.services;

import tn.esprit.skii.entities.Cours;

import java.util.List;

public interface ICoursService {
    Cours addCours(Cours cours);
    Cours updateCours(Cours cours);
    void deleteCoursById(Long id);
    Cours findCoursById(Long id);
    List<Cours> findAllCourss();
}

package tn.esprit.skii.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.skii.entities.Cours;
import tn.esprit.skii.entities.Inscription;
import tn.esprit.skii.entities.Moniteur;
import tn.esprit.skii.entities.Support;
import tn.esprit.skii.repositories.CoursRepository;
import tn.esprit.skii.repositories.MoniteurRepository;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class IMoniteurServiceImp implements IMoniteurService {

    @Autowired
    private MoniteurRepository moniteurRepository;

    @Autowired
    private CoursRepository coursRepository;

    @Override
    public Moniteur addMoniteur(Moniteur moniteur) {
        return moniteurRepository.save(moniteur);
    }

    @Override
    public Moniteur updateMoniteur(Moniteur moniteur) {
        return moniteurRepository.save(moniteur);
    }

    @Override
    public void deleteMoniteurById(Long id) {
        moniteurRepository.deleteById(id);
    }

    @Override
    public Moniteur findMoniteurById(Long id) {
        return moniteurRepository.findById(id).orElse(null);
    }

    @Override
    public List<Moniteur> findAllMoniteurs() {
        return moniteurRepository.findAll();
    }

    @Override
    public Moniteur addInstructorAndAssignToCourse(Moniteur moniteur, Long numCours) {
        Cours cours = coursRepository.findById(numCours).get();
        moniteur.setCoursSet(Set.of(cours));
        return moniteurRepository.save(moniteur);
    }

    @Override
    public List<Integer> numWeeksCourseOfInstructorBySupport(Long numInstructor, Support support) {
        Moniteur moniteur = findMoniteurById(numInstructor);
        Set<Cours> coursSet = moniteur.getCoursSet().stream().filter(c->c.getSupport()==support).collect(Collectors.toSet());
        return coursSet.stream().map(c->c.getInscriptionSet().stream().map(Inscription::getNumSemaine).reduce(Integer::sum).get()).toList();
    }
}

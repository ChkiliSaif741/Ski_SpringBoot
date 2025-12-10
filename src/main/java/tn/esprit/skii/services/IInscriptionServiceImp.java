package tn.esprit.skii.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.skii.entities.Cours;
import tn.esprit.skii.entities.Inscription;
import tn.esprit.skii.entities.Skieur;
import tn.esprit.skii.repositories.CoursRepository;
import tn.esprit.skii.repositories.InscriptionRepository;
import tn.esprit.skii.repositories.SkieurRepository;

import java.util.List;

@Service
public class IInscriptionServiceImp implements IInscriptionService {
    @Autowired
    private InscriptionRepository inscriptionRepository;

    @Autowired
    private SkieurRepository skieurRepository;

    @Autowired
    private CoursRepository coursRepository;

    @Override
    public Inscription addInscription(Inscription inscription) {
        return inscriptionRepository.save(inscription);
    }

    @Override
    public Inscription updateInscription(Inscription inscription) {
        return inscriptionRepository.save(inscription);
    }

    @Override
    public void deleteInscriptionById(Long id) {
        inscriptionRepository.deleteById(id);
    }

    @Override
    public Inscription findInscriptionById(Long id) {
        return inscriptionRepository.findById(id).orElse(null);
    }

    @Override
    public List<Inscription> findAllInscriptions() {
        return inscriptionRepository.findAll();
    }

    @Override
    public Inscription addRegistrationAndAssignToSkier(Inscription inscription, Long numSkieur) {
        Skieur skieur = skieurRepository.findById(numSkieur).get();
        inscription.setSkieur(skieur);
        return inscriptionRepository.save(inscription);
    }

    @Override
    public Inscription assignRegistrationToCourse(Long numInscription, Long numCours) {
        Cours cours = coursRepository.findById(numInscription).get();
        Inscription inscription = inscriptionRepository.findById(numCours).get();
        inscription.setCours(cours);
        cours.getInscriptionSet().add(inscription);
        coursRepository.save(cours);
        return  inscriptionRepository.save(inscription);
    }

    @Override
    public Inscription addRegistrationAndAssignToSkierAndCourse(Inscription inscription, Long numSkieur, Long numCours) {
        Skieur skieur = skieurRepository.findById(numSkieur).get();
        inscription.setSkieur(skieur);
        skieur.getInscriptionSet().add(inscription);
        skieurRepository.save(skieur);
        Cours cours = coursRepository.findById(numCours).get();
        inscription.setCours(cours);
        cours.getInscriptionSet().add(inscription);
        coursRepository.save(cours);
        return  inscriptionRepository.save(inscription);
    }
}

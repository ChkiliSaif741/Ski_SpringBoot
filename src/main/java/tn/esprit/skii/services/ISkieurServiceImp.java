package tn.esprit.skii.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.skii.entities.*;
import tn.esprit.skii.repositories.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ISkieurServiceImp implements ISkieurService{
    @Autowired
    private SkieurRepository skieurRepository;

    @Autowired
    private PisteRepository pisteRepository;

    @Autowired
    private InscriptionRepository inscriptionRepository;

    @Autowired
    private CoursRepository coursRepository;

    @Autowired
    private AbonnementRepository abonnementRepository;

    @Override
    public Skieur addSkieur(Skieur skieur) {
        return skieurRepository.save(skieur);
    }

    @Override
    public Skieur updateSkieur(Skieur skieur) {
        return skieurRepository.save(skieur);
    }

    @Override
    public void deleteSkieurById(Long id) {
        skieurRepository.deleteById(id);
    }

    @Override
    public Skieur findSkieurById(Long id) {
        return skieurRepository.findById(id).orElse(null);
    }

    @Override
    public List<Skieur> findAllSkieurs() {
        return skieurRepository.findAll();
    }

    @Override
    public Skieur assignSkierToPiste(Long numSkieur, Long numPiste) {
        Skieur skieur = findSkieurById(numSkieur);
        Piste piste = pisteRepository.findById(numPiste).get();
        piste.getSkieurSet().add(skieur);
        skieur.getPisteSet().add(piste);
        pisteRepository.save(piste);
        return skieurRepository.save(skieur);
    }

    @Override
    public Skieur addSkierAndAssignToCourse(Skieur skieur, Long numCours) {
        Cours cours = coursRepository.findById(numCours).get();
        Abonnement  abonnement = skieur.getAbonnement();
        abonnementRepository.save(abonnement);
        Set<Inscription> inscriptions = skieur.getInscriptionSet();
        inscriptions.forEach(inscription -> inscription.setCours(cours));
        inscriptionRepository.saveAll(inscriptions);
        return skieurRepository.save(skieur);
    }

    @Override
    public List<Skieur> retrieveSkiersBySubscriptionType(TypeAbonnement typeAbonnement) {
        return skieurRepository.retrieveSkiersBySubscriptionType(typeAbonnement);
    }
}

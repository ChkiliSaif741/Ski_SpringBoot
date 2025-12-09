package tn.esprit.skii.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.skii.entities.Abonnement;
import tn.esprit.skii.repositories.AbonnementRepository;

import java.util.List;

@Service
public class IAbonnementServiceImp implements IAbonnementService {
    @Autowired
    private AbonnementRepository abonnementRepository;

    @Override
    public Abonnement addAbonnement(Abonnement abonnement) {
        return abonnementRepository.save(abonnement);
    }

    @Override
    public Abonnement updateAbonnement(Abonnement abonnement) {
        return abonnementRepository.save(abonnement);
    }

    @Override
    public void deleteAbonnementById(Long id) {
        abonnementRepository.deleteById(id);
    }

    @Override
    public Abonnement findAbonnementById(Long id) {
        return abonnementRepository.findById(id).orElse(null);
    }

    @Override
    public List<Abonnement> findAllAbonnements() {
        return abonnementRepository.findAll();
    }
}

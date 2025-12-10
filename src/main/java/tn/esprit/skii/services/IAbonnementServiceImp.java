package tn.esprit.skii.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.skii.entities.Abonnement;
import tn.esprit.skii.entities.Skieur;
import tn.esprit.skii.entities.TypeAbonnement;
import tn.esprit.skii.repositories.AbonnementRepository;
import tn.esprit.skii.repositories.SkieurRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Service
public class IAbonnementServiceImp implements IAbonnementService {
    @Autowired
    private SkieurRepository skieurRepository;
    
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

    @Override
    public Set<Abonnement> getSubscriptionByType(TypeAbonnement type) {
        return abonnementRepository.getSubscriptionByType(type);
    }

    @Override
    public List<Abonnement> retrieveSubscriptionsByDates(LocalDate startDate, LocalDate endDate) {
        return abonnementRepository.retrieveSubscriptionsByDates(startDate, endDate);
    }

    @Scheduled(cron = "0 0 8 * * *")
    public void retrieveSubscriptions() {
        LocalDate today = LocalDate.now();
        LocalDate in7Days = today.plusDays(7);
        
        List<Abonnement> abonnements =
                abonnementRepository.retrieveSubscriptionsByDates(today, in7Days);

        System.out.println("---- Abonnements expirant dans les 7 jours ----");

        for (Abonnement a : abonnements) {
            Skieur s=skieurRepository.findByAbonnement(a);
            System.out.println(
                    "Abonnement n° " + a.getNumAbon() +
                            " | Skieur : " + s.getNumSkieur() + " - " +
                            s.getNomS() + " " +
                            s.getPrenomS()
            );
        }

        System.out.println("-----------------------------------------------");
    }

    @Scheduled(cron = "0 0 8 1 * *")
    public void showMonthlyRecurringRevenue() {
        LocalDate today = LocalDate.now();
        List<Abonnement> actifs = abonnementRepository.findActiveSubscriptions(today);

        float mrr = 0f;

        for (Abonnement a : actifs) {
            switch (a.getTypeAbon()) {
                case MENSUEL:
                    mrr += a.getPrixAbon();
                    break;
                case SEMESTRIEL:
                    mrr += a.getPrixAbon() / 6;
                    break;
                case ANNUEL:
                    mrr += a.getPrixAbon() / 12;
                    break;
            }
        }

        System.out.println("===== MRR (Monthly Recurring Revenue) =====");
        System.out.println("Revenu récurrent mensuel = " + mrr + " DT");
        System.out.println("==========================================");
    }
}

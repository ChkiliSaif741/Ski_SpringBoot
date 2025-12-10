package tn.esprit.skii.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;
import tn.esprit.skii.entities.Abonnement;
import tn.esprit.skii.entities.TypeAbonnement;
import tn.esprit.skii.services.IAbonnementServiceImp;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/abonnement")
public class AbonnementController {
    private final IAbonnementServiceImp abonnementServiceImp;

    @PostMapping
    public Abonnement addAbonnement(@RequestBody Abonnement abonnement) {
        return abonnementServiceImp.addAbonnement(abonnement);
    }

    @PutMapping
    public Abonnement updateAbonnement(@RequestBody Abonnement abonnement) {
        return abonnementServiceImp.updateAbonnement(abonnement);
    }

    @DeleteMapping("/{id}")
    public void deleteAbonnement(@PathVariable Long id) {
        abonnementServiceImp.deleteAbonnementById(id);
    }

    @Operation(summary = "Afficher les abonnements")
    @GetMapping
    public List<Abonnement> getAllAbonnement() {
        return abonnementServiceImp.findAllAbonnements();
    }

    @GetMapping("{id}")
    public Abonnement getAbonnementById(@PathVariable Long id) {
        return abonnementServiceImp.findAbonnementById(id);
    }

    @GetMapping("getSubscriptionByType/{type}")
    Set<Abonnement> getSubscriptionByType(@PathVariable TypeAbonnement type){
        return abonnementServiceImp.getSubscriptionByType(type);
    }

    @GetMapping("retrieveSubscriptionsByDates/{startDate}/{endDate}")
    List<Abonnement> retrieveSubscriptionsByDates(@PathVariable LocalDate startDate,@PathVariable LocalDate endDate) {
        return abonnementServiceImp.retrieveSubscriptionsByDates(startDate, endDate);
    }
}

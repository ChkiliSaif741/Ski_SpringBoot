package tn.esprit.skii.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.skii.entities.Abonnement;
import tn.esprit.skii.services.IAbonnementServiceImp;

import java.util.List;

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
}

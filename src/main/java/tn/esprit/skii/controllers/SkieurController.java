package tn.esprit.skii.controllers;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.skii.entities.Skieur;
import tn.esprit.skii.entities.TypeAbonnement;
import tn.esprit.skii.services.ISkieurServiceImp;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/skieur")
public class SkieurController {
    private final ISkieurServiceImp skieurServiceImp;

    @PostMapping
    public Skieur addSkieur(@RequestBody Skieur skieur) {
        return skieurServiceImp.addSkieur(skieur);
    }

    @PutMapping
    public Skieur updateSkieur(@RequestBody Skieur skieur) {
        return skieurServiceImp.updateSkieur(skieur);
    }

    @DeleteMapping("/{id}")
    public void deleteSkieur(@PathVariable Long id) {
        skieurServiceImp.deleteSkieurById(id);
    }

    @Operation(summary = "Afficher les skieurs")
    @GetMapping
    public List<Skieur> getAllSkieur() {
        return skieurServiceImp.findAllSkieurs();
    }

    @GetMapping("{id}")
    public Skieur getSkieurById(@PathVariable Long id) {
        return skieurServiceImp.findSkieurById(id);
    }

    @PostMapping("assignSkierToPiste/{numSkieur}/{numPiste}")
    public Skieur assignSkierToPiste(@PathVariable Long numSkieur, @PathVariable Long numPiste) {
        return skieurServiceImp.assignSkierToPiste(numSkieur, numPiste);
    }

    @PostMapping("addSkierAndAssignToCourse/{numCours}")
    public Skieur addSkierAndAssignToCourse(@RequestBody Skieur skieur, @PathVariable Long numCours) {
        return skieurServiceImp.addSkierAndAssignToCourse(skieur,numCours);
    }

    @GetMapping("retrieveSkiersBySubscriptionType/{typeAbonnement}")
    List<Skieur> retrieveSkiersBySubscriptionType(@PathVariable TypeAbonnement typeAbonnement){
        return skieurServiceImp.retrieveSkiersBySubscriptionType(typeAbonnement);
    }
}

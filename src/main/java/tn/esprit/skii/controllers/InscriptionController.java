package tn.esprit.skii.controllers;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.skii.entities.Cours;
import tn.esprit.skii.entities.Inscription;
import tn.esprit.skii.entities.Skieur;
import tn.esprit.skii.services.IInscriptionServiceImp;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/inscription")
public class InscriptionController {
    private final IInscriptionServiceImp inscriptionServiceImp;

    @PostMapping
    public Inscription addInscription(@RequestBody Inscription inscription) {
        return inscriptionServiceImp.addInscription(inscription);
    }

    @PutMapping
    public Inscription updateInscription(@RequestBody Inscription inscription) {
        return inscriptionServiceImp.updateInscription(inscription);
    }

    @DeleteMapping("/{id}")
    public void deleteInscription(@PathVariable Long id) {
        inscriptionServiceImp.deleteInscriptionById(id);
    }

    @Operation(summary = "Afficher les inscriptions")
    @GetMapping
    public List<Inscription> getAllInscription() {
        return inscriptionServiceImp.findAllInscriptions();
    }

    @GetMapping("{id}")
    public Inscription getInscriptionById(@PathVariable Long id) {
        return inscriptionServiceImp.findInscriptionById(id);
    }

    @PostMapping("addRegistrationAndAssignToSkier/{numSkieur}")
    public Inscription addRegistrationAndAssignToSkier(@RequestBody Inscription inscription,@PathVariable Long numSkieur) {
        return inscriptionServiceImp.addRegistrationAndAssignToSkier(inscription, numSkieur);
    }

    @PostMapping("assignRegistrationToCourse/{numInscription}/{numCours}")
    public Inscription assignRegistrationToCourse(@PathVariable Long numInscription,@PathVariable Long numCours) {
        return inscriptionServiceImp.assignRegistrationToCourse(numInscription, numCours);
    }

    @PostMapping("addRegistrationAndAssignToSkierAndCourse/{numSkieur}/{numCours}")
    Inscription addRegistrationAndAssignToSkierAndCourse(@RequestBody Inscription inscription,@PathVariable Long numSkieur,@PathVariable Long numCours){
        return inscriptionServiceImp.addRegistrationAndAssignToSkierAndCourse(inscription, numSkieur, numCours);
    }
}

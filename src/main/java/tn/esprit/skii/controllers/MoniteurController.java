package tn.esprit.skii.controllers;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.skii.entities.Moniteur;
import tn.esprit.skii.entities.Support;
import tn.esprit.skii.services.IMoniteurServiceImp;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/moniteur")
public class MoniteurController {
    private final IMoniteurServiceImp moniteurServiceImp;

    @PostMapping
    public Moniteur addMoniteur(@RequestBody Moniteur moniteur) {
        return moniteurServiceImp.addMoniteur(moniteur);
    }

    @PutMapping
    public Moniteur updateMoniteur(@RequestBody Moniteur moniteur) {
        return moniteurServiceImp.updateMoniteur(moniteur);
    }

    @DeleteMapping("/{id}")
    public void deleteMoniteur(@PathVariable Long id) {
        moniteurServiceImp.deleteMoniteurById(id);
    }

    @Operation(summary = "Afficher les moniteurs")
    @GetMapping
    public List<Moniteur> getAllMoniteur() {
        return moniteurServiceImp.findAllMoniteurs();
    }

    @GetMapping("{id}")
    public Moniteur getMoniteurById(@PathVariable Long id) {
        return moniteurServiceImp.findMoniteurById(id);
    }

    @PostMapping("addInstructorAndAssignToCourse/{numCours}")
    public Moniteur addInstructorAndAssignToCourse(@RequestBody() Moniteur moniteur,@PathVariable Long numCours) {
        return moniteurServiceImp.addInstructorAndAssignToCourse(moniteur,numCours);
    }

    @GetMapping("numWeeksCourseOfInstructorBySupport/{numInstructor}/{support}")
    public List<Integer> numWeeksCourseOfInstructorBySupport(@PathVariable Long numInstructor,@PathVariable Support support){
        return moniteurServiceImp.numWeeksCourseOfInstructorBySupport(numInstructor,support);
    }

    }

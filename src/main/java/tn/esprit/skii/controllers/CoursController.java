package tn.esprit.skii.controllers;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.skii.entities.Cours;
import tn.esprit.skii.services.ICoursServiceImp;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/cours")
public class CoursController {
    private final ICoursServiceImp coursServiceImp;

    @PostMapping
    public Cours addCours(@RequestBody Cours cours) {
        return coursServiceImp.addCours(cours);
    }

    @PutMapping
    public Cours updateCours(@RequestBody Cours cours) {
        return coursServiceImp.updateCours(cours);
    }

    @DeleteMapping("/{id}")
    public void deleteCours(@PathVariable Long id) {
        coursServiceImp.deleteCoursById(id);
    }

    @Operation(summary = "Afficher les courss")
    @GetMapping
    public List<Cours> getAllCours() {
        return coursServiceImp.findAllCourss();
    }

    @GetMapping("{id}")
    public Cours getCoursById(@PathVariable Long id) {
        return coursServiceImp.findCoursById(id);
    }
}

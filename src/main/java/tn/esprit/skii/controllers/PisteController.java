package tn.esprit.skii.controllers;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.skii.entities.Piste;
import tn.esprit.skii.services.IPisteServiceImp;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/piste")
public class PisteController {
    private final IPisteServiceImp pisteServiceImp;

    @PostMapping
    public Piste addPiste(@RequestBody Piste piste) {
        return pisteServiceImp.addPiste(piste);
    }

    @PutMapping
    public Piste updatePiste(@RequestBody Piste piste) {
        return pisteServiceImp.updatePiste(piste);
    }/*

    @PutMapping
    public ResponseEntity<?> updatePistee(@RequestBody Piste piste) {
        try{
            return  ResponseEntity.ok(pisteServiceImp.updatePiste(piste));
        }
        catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }*/

    @DeleteMapping("/{id}")
    public void deletePiste(@PathVariable Long id) {
        pisteServiceImp.deletePisteById(id);
    }

    @Operation(summary = "Afficher les pistes")
    @GetMapping
    public List<Piste> getAllPiste() {
        return pisteServiceImp.findAllPistes();
    }

    @GetMapping("{id}")
    public Piste getPisteById(@PathVariable Long id) {
        return pisteServiceImp.findPisteById(id);
    }
}
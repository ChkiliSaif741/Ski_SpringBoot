package tn.esprit.skii.services;

import tn.esprit.skii.entities.Piste;

import java.util.List;

public interface IPisteService {
    Piste addPiste(Piste piste);
    Piste updatePiste(Piste piste);
    void deletePisteById(Long id);
    Piste findPisteById(Long id);
    List<Piste> findAllPistes();
}

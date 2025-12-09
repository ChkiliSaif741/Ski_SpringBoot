package tn.esprit.skii.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.skii.entities.Piste;
import tn.esprit.skii.repositories.PisteRepository;

import java.util.List;

@Service
public class IPisteServiceImp implements IPisteService {
    @Autowired
    private PisteRepository pisteRepository;
    @Override
    public Piste addPiste(Piste piste) {
        return pisteRepository.save(piste);
    }

    @Override
    public Piste updatePiste(Piste piste) {
        return pisteRepository.save(piste);
    }

    @Override
    public void deletePisteById(Long id) {
        pisteRepository.deleteById(id);
    }

    @Override
    public Piste findPisteById(Long id) {
        return pisteRepository.findById(id).orElse(null);
    }

    @Override
    public List<Piste> findAllPistes() {
        return pisteRepository.findAll();
    }
}

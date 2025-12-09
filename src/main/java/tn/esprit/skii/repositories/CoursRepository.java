package tn.esprit.skii.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.skii.entities.Cours;

public interface CoursRepository extends JpaRepository<Cours, Long> {
}

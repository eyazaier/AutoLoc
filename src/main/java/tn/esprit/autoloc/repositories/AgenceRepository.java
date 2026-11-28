package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    List<Agence> findByVille(String ville);

    List<Agence> findByNomEndingWith(String nom);
}

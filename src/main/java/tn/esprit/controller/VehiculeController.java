package tn.esprit.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.services.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@Tag(name = "Véhicules", description = "CRUD des véhicules de location")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    public VehiculeController(IVehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @PostMapping
    @Operation(summary = "Ajouter un véhicule")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Véhicule créé"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    public ResponseEntity<Vehicule> addVehicule(@RequestBody(required = false) Vehicule vehicule) {
        if (vehicule == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            return ResponseEntity.status(201).body(vehiculeService.save(vehicule));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    @Operation(summary = "Afficher tous les véhicules")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules retournée")
    })
    public ResponseEntity<List<Vehicule>> getAllVehicules() {
        return ResponseEntity.ok(vehiculeService.findAll());
    }

    @GetMapping("/recherche")
    @Operation(summary = "Rechercher les véhicules par marque")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules de la marque retournée"),
            @ApiResponse(responseCode = "400", description = "Marque invalide")
    })
    public ResponseEntity<List<Vehicule>> getVehiculesByMarque(@RequestParam String marque) {
        if (marque.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(vehiculeService.findByMarque(marque));
    }

    @GetMapping("/categorie")
    @Operation(summary = "Rechercher les véhicules par catégorie")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules de la catégorie retournée"),
            @ApiResponse(responseCode = "400", description = "Catégorie invalide")
    })
    public ResponseEntity<List<Vehicule>> getVehiculesByCategorie(@RequestParam CategorieVehicule categorie) {
        return ResponseEntity.ok(vehiculeService.findByCategorie(categorie));
    }

    @GetMapping("/statut")
    @Operation(summary = "Rechercher les véhicules par statut")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules du statut retournée"),
            @ApiResponse(responseCode = "400", description = "Statut invalide")
    })
    public ResponseEntity<List<Vehicule>> getVehiculesByStatut(@RequestParam StatutVehicule statut) {
        return ResponseEntity.ok(vehiculeService.findByStatut(statut));
    }

    @GetMapping("/recherche/marque-contains")
    @Operation(summary = "Rechercher les véhicules dont la marque contient une chaîne")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules retournée"),
            @ApiResponse(responseCode = "400", description = "Chaîne invalide")
    })
    public ResponseEntity<List<Vehicule>> getVehiculesByMarqueContaining(@RequestParam String marque) {
        if (marque.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(vehiculeService.findByMarqueContaining(marque));
    }

    @GetMapping("/recherche/modele-prefix")
    @Operation(summary = "Rechercher les véhicules dont le modèle commence par une chaîne")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules retournée"),
            @ApiResponse(responseCode = "400", description = "Chaîne invalide")
    })
    public ResponseEntity<List<Vehicule>> getVehiculesByModeleStartingWith(@RequestParam String modele) {
        if (modele.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(vehiculeService.findByModeleStartingWith(modele));
    }

    @GetMapping("/recherche/tarif-gt")
    @Operation(summary = "Rechercher les véhicules dont le tarif est supérieur à un montant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules retournée"),
            @ApiResponse(responseCode = "400", description = "Montant invalide")
    })
    public ResponseEntity<List<Vehicule>> getVehiculesByTarifGreaterThan(@RequestParam BigDecimal tarif) {
        return ResponseEntity.ok(vehiculeService.findByTarifJournalierGreaterThan(tarif));
    }

    @GetMapping("/recherche/tarif-lt")
    @Operation(summary = "Rechercher les véhicules dont le tarif est inférieur à un montant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules retournée"),
            @ApiResponse(responseCode = "400", description = "Montant invalide")
    })
    public ResponseEntity<List<Vehicule>> getVehiculesByTarifLessThan(@RequestParam BigDecimal tarif) {
        return ResponseEntity.ok(vehiculeService.findByTarifJournalierLessThan(tarif));
    }

    @GetMapping("/recherche/tarif-gte")
    @Operation(summary = "Rechercher les véhicules dont le tarif est supérieur ou égal à un montant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules retournée"),
            @ApiResponse(responseCode = "400", description = "Montant invalide")
    })
    public ResponseEntity<List<Vehicule>> getVehiculesByTarifGreaterThanEqual(@RequestParam BigDecimal tarif) {
        return ResponseEntity.ok(vehiculeService.findByTarifJournalierGreaterThanEqual(tarif));
    }

    @GetMapping("/recherche/marque-statut")
    @Operation(summary = "Rechercher les véhicules d'une marque avec un statut donné")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules retournée"),
            @ApiResponse(responseCode = "400", description = "Critères invalides")
    })
    public ResponseEntity<List<Vehicule>> getVehiculesByMarqueAndStatut(@RequestParam String marque,
                                                                        @RequestParam StatutVehicule statut) {
        if (marque.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(vehiculeService.findByMarqueAndStatut(marque, statut));
    }

    @GetMapping("/recherche/suv-ou-berline")
    @Operation(summary = "Rechercher les véhicules SUV ou BERLINE")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules retournée")
    })
    public ResponseEntity<List<Vehicule>> getVehiculesSuvOuBerline() {
        return ResponseEntity.ok(vehiculeService.findByCategorieOrCategorie(
                CategorieVehicule.SUV, CategorieVehicule.BERLINE));
    }

    @GetMapping("/recherche/marque-tarif-lt")
    @Operation(summary = "Rechercher les véhicules d'une marque dont le tarif est inférieur à un montant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules retournée"),
            @ApiResponse(responseCode = "400", description = "Critères invalides")
    })
    public ResponseEntity<List<Vehicule>> getVehiculesByMarqueAndTarifLessThan(@RequestParam String marque,
                                                                                @RequestParam BigDecimal tarif) {
        if (marque.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(vehiculeService.findByMarqueAndTarifJournalierLessThan(marque, tarif));
    }

    @GetMapping("/disponibles/tri-tarif-croissant")
    @Operation(summary = "Afficher les véhicules disponibles classés par tarif croissant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules disponibles triée retournée")
    })
    public ResponseEntity<List<Vehicule>> getVehiculesDisponiblesParTarifCroissant() {
        return ResponseEntity.ok(vehiculeService.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE));
    }

    @GetMapping("/tri/tarif-decroissant")
    @Operation(summary = "Afficher les véhicules classés par tarif décroissant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules triée retournée")
    })
    public ResponseEntity<List<Vehicule>> getVehiculesParTarifDecroissant() {
        return ResponseEntity.ok(vehiculeService.findByOrderByTarifJournalierDesc());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Afficher un véhicule par ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
            @ApiResponse(responseCode = "400", description = "Identifiant invalide"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public ResponseEntity<Vehicule> getVehiculeById(@PathVariable Long id) {
        if (id <= 0) {
            return ResponseEntity.badRequest().build();
        }
        Vehicule vehicule = vehiculeService.findById(id);
        if (vehicule == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(vehicule);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Véhicule modifié"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public ResponseEntity<Vehicule> updateVehicule(@PathVariable Long id,
                                                    @RequestBody(required = false) Vehicule vehicule) {
        if (id <= 0 || vehicule == null) {
            return ResponseEntity.badRequest().build();
        }
        if (vehiculeService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        vehicule.setIdVehicule(id);
        try {
            return ResponseEntity.ok(vehiculeService.save(vehicule));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un véhicule")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Véhicule supprimé"),
            @ApiResponse(responseCode = "400", description = "Identifiant invalide ou véhicule référencé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public ResponseEntity<Void> deleteVehicule(@PathVariable Long id) {
        if (id <= 0) {
            return ResponseEntity.badRequest().build();
        }
        if (vehiculeService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        try {
            vehiculeService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    @Operation(summary = "Affecter un équipement à un véhicule")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Équipement affecté au véhicule"),
            @ApiResponse(responseCode = "400", description = "Identifiants invalides"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    })
    public ResponseEntity<Vehicule> affecterEquipement(@PathVariable Long idVehicule,
                                                       @PathVariable Long idEquipement) {
        if (idVehicule == null || idVehicule <= 0 || idEquipement == null || idEquipement <= 0) {
            return ResponseEntity.badRequest().build();
        }
        try {
            return ResponseEntity.ok(vehiculeService.affecterEquipement(idVehicule, idEquipement));
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Équipement désaffecté du véhicule"),
            @ApiResponse(responseCode = "400", description = "Identifiants invalides"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    })
    public ResponseEntity<Vehicule> desaffecterEquipement(@PathVariable Long idVehicule,
                                                          @PathVariable Long idEquipement) {
        if (idVehicule == null || idVehicule <= 0 || idEquipement == null || idEquipement <= 0) {
            return ResponseEntity.badRequest().build();
        }
        try {
            return ResponseEntity.ok(vehiculeService.desaffecterEquipement(idVehicule, idEquipement));
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

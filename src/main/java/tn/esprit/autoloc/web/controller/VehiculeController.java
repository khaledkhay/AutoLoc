package tn.esprit.autoloc.web.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.VehiculeServiceIMPL;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@AllArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {
    VehiculeServiceIMPL vehiculeServiceIMPL;
    @GetMapping
    public List<Vehicule> afficherTout() {
        return vehiculeServiceIMPL.listerTous();
    }

    @GetMapping("/{id}")
    public Vehicule obtenirParId(@PathVariable Long id) {
        return vehiculeServiceIMPL.obtenirParId(id);
    }

    @PostMapping
    public Vehicule creerVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeServiceIMPL.creer(vehicule);

    }

    @PutMapping
    public Vehicule mettreAjourVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeServiceIMPL.mettreAJour(vehicule);
    }

    @DeleteMapping("/{id}")
    public void supprimerVehicule(@PathVariable Long id) {
        vehiculeServiceIMPL.supprimer(id);
    }

    @PutMapping("/{idVehicule}/equipement/{idEquipement}")
    public Vehicule affecterVehiculeEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        System.out.println("Route affectation appelée");

        return vehiculeServiceIMPL.affecterVehiculeEquipement(
                idVehicule, idEquipement);
    }
}

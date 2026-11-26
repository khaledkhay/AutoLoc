package tn.esprit.autoloc.web.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.MaintenanceServiceIMPL;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/maintenance")
public class MaintenanceController {

    MaintenanceServiceIMPL maintenanceServiceIMPL;
    @GetMapping
    public List<Maintenance> listerTous() {
        return maintenanceServiceIMPL.listerTous();
    }

    @GetMapping("/{id}")
    public Maintenance obtenirParId(@PathVariable Long id) {
        return maintenanceServiceIMPL.obtenirParId(id);
    }

    @PutMapping
    public Maintenance mettreAjour(@RequestBody Maintenance maintenance) {
        return maintenanceServiceIMPL.creer(maintenance);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        maintenanceServiceIMPL.supprimer(id);
    }

    @PutMapping("/{idMaintenance}/vehicule/{idVehicule}")
    public Maintenance affecterMaintenanceVehicule(
            @PathVariable Long idMaintenance,
            @PathVariable Long idVehicule) {
        return maintenanceServiceIMPL.affecterMaintenanceVehicule(idMaintenance, idVehicule);
    }
}

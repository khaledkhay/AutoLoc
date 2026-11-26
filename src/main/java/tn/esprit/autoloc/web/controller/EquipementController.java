package tn.esprit.autoloc.web.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.service.EquipementServiceIMPL;

import java.util.List;

@RestController
@RequestMapping("/equipements")
@AllArgsConstructor
public class EquipementController {
    EquipementServiceIMPL service;

    @GetMapping
    public List<Equipement> listerTous() {
        return service.listerTous();
    }

    @GetMapping("/{id}")
    public Equipement obtenirParId(@PathVariable Long id) {
        return service.obtenirParId(id);
    }

    @PostMapping
    public Equipement creer(@RequestBody Equipement equipement) {
        return service.creer(equipement);
    }

    @PutMapping
    public Equipement mettreAjour(@RequestBody Equipement equipement) {
        return service.mettreAJour(equipement);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        service.supprimer(id);
    }


}

package tn.esprit.autoloc.web.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.ContratServiceIMPL;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/contrat")
public class ContratController {

    ContratServiceIMPL contratServiceIMPL;

    @GetMapping
    public List<Contrat> afficherTous() {
        return contratServiceIMPL.listerTous();
    }

    @GetMapping("/{id}")
    public Contrat obtenirParId(@PathVariable Long id) {
        return contratServiceIMPL.obtenirParId(id);
    }

    @PostMapping
    public Contrat creeContrat(@RequestBody Contrat contrat) {
        return contratServiceIMPL.creer(contrat);
    }

    @PutMapping
    public Contrat mettreAjourContrat(@RequestBody Contrat contrat) {
        return contratServiceIMPL.creer(contrat);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        contratServiceIMPL.supprimer(id);
    }
}

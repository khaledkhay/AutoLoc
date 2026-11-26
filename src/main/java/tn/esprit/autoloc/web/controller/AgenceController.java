
package tn.esprit.autoloc.web.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/agences")
public class AgenceController {

    private final IAgenceService agenceService;

    @PostMapping
    public Agence creer(@RequestBody Agence agence) {
        return agenceService.creer(agence);
    }

    @GetMapping("/{id}")
    public Agence obtenirParId(@PathVariable Long id) {
        return agenceService.obtenirParId(id);
    }

    @GetMapping
    public List<Agence> listerTous() {
        return agenceService.listerTous();
    }

    @PutMapping
    public Agence mettreAJour(@RequestBody Agence agence) {
        return agenceService.mettreAJour(agence);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        agenceService.supprimer(id);
    }
}

package tn.esprit.autoloc.web.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.IEmployeeService;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/employes")
public class EmployeController {

    private final IEmployeeService employeeService;

    @PostMapping
    public Employe creer(@RequestBody Employe employe) {
        return employeeService.creer(employe);
    }

    @GetMapping("/{id}")
    public Employe obtenirParId(@PathVariable Long id) {
        return employeeService.obtenirParId(id);
    }

    @GetMapping
    public List<Employe> listerTous() {
        return employeeService.listerTous();
    }

    @PutMapping
    public Employe mettreAJour(@RequestBody Employe employe) {
        return employeeService.mettreAJour(employe);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        employeeService.supprimer(id);
    }

    @GetMapping("/affecterAgenceEmploye/{idAgence}/{idEmploye}")
    public Employe affecterAgence(@PathVariable Long idEmploye, @PathVariable Long idAgence) {
        return employeeService.affecterAgenceEmploye(idAgence, idEmploye);
    }
}

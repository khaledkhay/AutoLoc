package tn.esprit.autoloc.service;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Employe;
import java.util.List;

@Service
public interface IEmployeeService {
    Employe creer(Employe employe);;
    Employe obtenirParId(Long id);
    List<Employe> listerTous();
    Employe mettreAJour(Employe employe);
    void supprimer(Long id);
    Employe affecterAgenceEmploye(Long idAgence, Long idEmploye);
}

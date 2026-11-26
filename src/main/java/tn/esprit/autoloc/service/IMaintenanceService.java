package tn.esprit.autoloc.service;
import tn.esprit.autoloc.domain.Maintenance;

import java.util.List;

public interface IMaintenanceService {
    Maintenance creer(Maintenance maintenance);;
    Maintenance obtenirParId(Long id);
    List<Maintenance> listerTous();
    Maintenance mettreAJour(Maintenance maintenance);
    void supprimer(Long id);
    Maintenance affecterMaintenanceVehicule(Long idMaintenance, Long idVehicule);
}

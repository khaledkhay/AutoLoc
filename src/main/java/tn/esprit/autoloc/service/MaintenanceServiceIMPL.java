package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.MaintenanceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.util.List;

@Service
public class MaintenanceServiceIMPL implements IMaintenanceService{

    MaintenanceRepository maintenanceRepository;
    VehiculeRepository vehiculeRepository;

    @Override
    public Maintenance creer(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public Maintenance obtenirParId(Long id) {
        return maintenanceRepository.findById(id).orElse(null);
    }

    @Override
    public List<Maintenance> listerTous() {
        return (List<Maintenance>) maintenanceRepository.findAll();
    }

    @Override
    public Maintenance mettreAJour(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public void supprimer(Long id) {
        maintenanceRepository.deleteById(id);
    }

    @Override
    public Maintenance affecterMaintenanceVehicule(Long idMaintenance, Long idVehicule) {
        Maintenance maintenance = maintenanceRepository.findById(idMaintenance).orElse(null);
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);

        assert maintenance != null;
        assert vehicule != null;

        maintenance.setVehicule(vehicule);
        return maintenanceRepository.save(maintenance);
    }
}

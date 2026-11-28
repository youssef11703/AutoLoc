package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Maintenance;
import tn.esprit.autoloc.autolocapi.web.dto.MaintenanceVehicleRequestDTO;
import tn.esprit.autoloc.autolocapi.web.dto.MaintenanceVehicleResponseDTO;

import java.util.List;

public interface IMaintenanceService {
    Maintenance create(Maintenance maintenance);
    Maintenance findById(Long id);
    List<Maintenance> findAll();
    List<Maintenance> findByVehicleId(Long vehicleId);
    Maintenance update(Long id, Maintenance maintenance);
    MaintenanceVehicleResponseDTO assignMaintenanceToVehicle(MaintenanceVehicleRequestDTO dto);
    void deleteById(Long id);
}
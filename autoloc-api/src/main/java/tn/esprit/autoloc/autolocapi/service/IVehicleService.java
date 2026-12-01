package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Vehicle;
import tn.esprit.autoloc.autolocapi.web.dto.VehicleEquipementRequestDTO;
import tn.esprit.autoloc.autolocapi.web.dto.VehicleEquipementResponseDTO;

import java.util.List;

public interface IVehicleService {
    Vehicle create(Vehicle vehicle);
    Vehicle findById(Long id);
    List<Vehicle> findAll();
    List<Vehicle> findByContratId(Long contratId);
    List<Vehicle> findByMaintenanceId(Long maintenanceId);
    List<Vehicle> findByMaintenanceIdJPQL(Long maintenanceId);
    List<Vehicle> findByMaintenanceIdSQL(Long maintenanceId);
    Vehicle update(Long id, Vehicle vehicle);
    Vehicle assignToAgence(Long vehicleId, Long agenceId);
    VehicleEquipementResponseDTO assignEquipementToVehicle(VehicleEquipementRequestDTO dto);
    void deleteById(Long id);
}
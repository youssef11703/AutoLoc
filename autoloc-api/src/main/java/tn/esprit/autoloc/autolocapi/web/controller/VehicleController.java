package tn.esprit.autoloc.autolocapi.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Vehicle;
import tn.esprit.autoloc.autolocapi.service.IVehicleService;
import tn.esprit.autoloc.autolocapi.web.dto.VehicleEquipementRequestDTO;
import tn.esprit.autoloc.autolocapi.web.dto.VehicleEquipementResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final IVehicleService vehicleService;

    @GetMapping
    public List<Vehicle> findAll() { return vehicleService.findAll(); }

    @GetMapping("/{id}")
    public Vehicle findById(@PathVariable Long id) { return vehicleService.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicle create(@RequestBody Vehicle vehicle) { return vehicleService.create(vehicle); }

    @PutMapping("/{id}")
    public Vehicle update(@PathVariable Long id, @RequestBody Vehicle vehicle) { return vehicleService.update(id, vehicle); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) { vehicleService.deleteById(id); }

    @PutMapping("/{vehicleId}/agence/{agenceId}")
    public Vehicle assignToAgence(@PathVariable Long vehicleId, @PathVariable Long agenceId) {
        return vehicleService.assignToAgence(vehicleId, agenceId);
    }

    @PutMapping("/affecter-equipement")
    public VehicleEquipementResponseDTO assignEquipementToVehicle(
            @Valid @RequestBody VehicleEquipementRequestDTO dto) {
        return vehicleService.assignEquipementToVehicle(dto);
    }

    @GetMapping("/contrat/{contratId}")
    public List<Vehicle> findByContratId(@PathVariable Long contratId) {
        return vehicleService.findByContratId(contratId);
    }

    @GetMapping("/maintenance/{maintenanceId}")
    public List<Vehicle> findByMaintenanceId(@PathVariable Long maintenanceId) {
        return vehicleService.findByMaintenanceId(maintenanceId);
    }

    @GetMapping("/maintenance/{maintenanceId}/jpql")
    public List<Vehicle> findByMaintenanceIdJPQL(@PathVariable Long maintenanceId) {
        return vehicleService.findByMaintenanceIdJPQL(maintenanceId);
    }

    @GetMapping("/maintenance/{maintenanceId}/sql")
    public List<Vehicle> findByMaintenanceIdSQL(@PathVariable Long maintenanceId) {
        return vehicleService.findByMaintenanceIdSQL(maintenanceId);
    }
}
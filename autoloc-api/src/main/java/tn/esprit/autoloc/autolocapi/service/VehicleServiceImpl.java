package tn.esprit.autoloc.autolocapi.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import tn.esprit.autoloc.autolocapi.domain.Vehicle;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.IEquipementRepository;
import tn.esprit.autoloc.autolocapi.repository.IVehicleRepository;
import tn.esprit.autoloc.autolocapi.web.dto.VehicleEquipementRequestDTO;
import tn.esprit.autoloc.autolocapi.web.dto.VehicleEquipementResponseDTO;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements IVehicleService {

    private final IVehicleRepository vehicleRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;

    @Override
    public Vehicle create(Vehicle vehicle) {
        if (vehicle.getIdVehicle() != null) {
            throw new IllegalArgumentException("Un nouveau véhicule ne doit pas avoir d'identifiant");
        }
        validateVehicle(vehicle);
        return vehicleRepository.save(vehicle);
    }

    @Override
    public Vehicle findById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle", id));
    }

    @Override
    public List<Vehicle> findAll() {
        return vehicleRepository.findAll();
    }

    @Override
    public Vehicle update(Long id, Vehicle vehicle) {
        Vehicle existant = findById(id);
        validateVehicle(vehicle);
        existant.setImmatriculation(vehicle.getImmatriculation());
        existant.setMarque(vehicle.getMarque());
        existant.setModele(vehicle.getModele());
        existant.setCategorie(vehicle.getCategorie());
        existant.setTarifJournalier(vehicle.getTarifJournalier());
        existant.setStatut(vehicle.getStatut());
        return vehicleRepository.save(existant);
    }

    @Override
    public Vehicle assignToAgence(Long vehicleId, Long agenceId) {
        Vehicle vehicle = findById(vehicleId);
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", agenceId));

        vehicle.setAgence(agence);
        return vehicleRepository.save(vehicle);
    }

    @Override
    @Transactional
    public VehicleEquipementResponseDTO assignEquipementToVehicle(VehicleEquipementRequestDTO dto) {
        Vehicle vehicle = findById(dto.getVehicleId());
        Equipement equipement = equipementRepository.findById(dto.getEquipementId())
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", dto.getEquipementId()));

        vehicle.getEquipements().add(equipement);
        vehicleRepository.save(vehicle);

        VehicleEquipementResponseDTO response = new VehicleEquipementResponseDTO();
        response.setVehicleId(vehicle.getIdVehicle());
        response.setEquipementId(equipement.getIdEquipement());
        response.setImmatriculation(vehicle.getImmatriculation());
        response.setLibelle(equipement.getLibelle());
        return response;
    }

    @Override
    public void deleteById(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicle", id);
        }
        vehicleRepository.deleteById(id);
    }

    @Override
    public List<Vehicle> findByContratId(Long contratId) {
        return vehicleRepository.findByContratId(contratId);
    }

    @Override
    public List<Vehicle> findByMaintenanceIdJPQL(Long maintenanceId) {
        return vehicleRepository.findByMaintenanceIdJPQL(maintenanceId);
    }

    @Override
    public List<Vehicle> findByMaintenanceIdSQL(Long maintenanceId) {
        return vehicleRepository.findByMaintenanceIdSQL(maintenanceId);
    }

    @Override
    public List<Vehicle> findByMaintenanceId(Long maintenanceId) {
        return vehicleRepository.findByMaintenanceId(maintenanceId);
    }

    private void validateVehicle(Vehicle vehicle) {
        if (vehicle.getTarifJournalier() == null
                || vehicle.getTarifJournalier().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le tarif journalier ne peut pas être négatif");
        }
    }
}
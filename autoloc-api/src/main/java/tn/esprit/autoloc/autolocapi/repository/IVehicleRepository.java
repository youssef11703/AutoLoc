package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autolocapi.domain.Vehicle;

import java.util.List;

public interface IVehicleRepository extends JpaRepository<Vehicle, Long> {

    @Query("select r.vehicle from Contrat c join c.reservation r where c.idContrat = :contratId")
    List<Vehicle> findByContratId(@Param("contratId") Long contratId);

    @Query("select m.vehicle from Maintenance m where m.idMaintenance = :maintenanceId")
    List<Vehicle> findByMaintenanceId(@Param("maintenanceId") Long maintenanceId);
}

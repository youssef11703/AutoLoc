package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autolocapi.domain.Maintenance;

import java.util.List;

public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {

    @Query("select m from Maintenance m where m.vehicle.idVehicle = :vehicleId")
    List<Maintenance> findByVehicleId(@Param("vehicleId") Long vehicleId);
}
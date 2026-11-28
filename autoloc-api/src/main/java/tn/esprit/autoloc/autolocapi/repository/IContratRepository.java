package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autolocapi.domain.Contrat;

import java.util.List;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    @Query("select c from Contrat c where c.reservation.vehicle.idVehicle = :vehicleId")
    List<Contrat> findByVehicleId(@Param("vehicleId") Long vehicleId);
}
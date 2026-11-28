package tn.esprit.autoloc.autolocapi.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import tn.esprit.autoloc.autolocapi.domain.*;
import tn.esprit.autoloc.autolocapi.web.dto.*;

@Mapper(componentModel="spring", unmappedTargetPolicy=ReportingPolicy.IGNORE)
public interface EntityMapper {
 AgenceDTO toAgenceDTO(Agence entity);
 @Mapping(target="vehicles",ignore=true) @Mapping(target="employees",ignore=true) Agence toAgence(AgenceDTO dto);
 @Mapping(source="agence.idAgence",target="agenceId") VehicleDTO toVehicleDTO(Vehicle entity);
 @Mapping(target="agence",ignore=true) @Mapping(target="equipements",ignore=true) @Mapping(target="maintenances",ignore=true) Vehicle toVehicle(VehicleDTO dto);
 ClientDTO toClientDTO(Client entity);
 @Mapping(target="reservations",ignore=true) Client toClient(ClientDTO dto);
 @Mapping(source="reservation.idReservation",target="reservationId") ContratDTO toContratDTO(Contrat entity);
 @Mapping(target="paiements",ignore=true) @Mapping(target="reservation",ignore=true) Contrat toContrat(ContratDTO dto);
 @Mapping(source="agence.idAgence",target="agenceId") EmployeeDTO toEmployeeDTO(Employee entity);
 @Mapping(target="agence",ignore=true) Employee toEmployee(EmployeeDTO dto);
 EquipementDTO toEquipementDTO(Equipement entity);
 @Mapping(target="vehicles",ignore=true) Equipement toEquipement(EquipementDTO dto);
 @Mapping(source="vehicle.idVehicle",target="vehicleId") MaintenanceDTO toMaintenanceDTO(Maintenance entity);
 @Mapping(target="vehicle",ignore=true) Maintenance toMaintenance(MaintenanceDTO dto);
 @Mapping(source="contrat.idContrat",target="contratId") PaiementDTO toPaiementDTO(Paiement entity);
 @Mapping(target="contrat",ignore=true) Paiement toPaiement(PaiementDTO dto);
 @Mapping(source="client.idClient",target="clientId") @Mapping(source="vehicle.idVehicle",target="vehicleId") ReservationDTO toReservationDTO(Reservation entity);
 @Mapping(target="client",ignore=true) @Mapping(target="vehicle",ignore=true) @Mapping(target="contrat",ignore=true) Reservation toReservation(ReservationDTO dto);
}


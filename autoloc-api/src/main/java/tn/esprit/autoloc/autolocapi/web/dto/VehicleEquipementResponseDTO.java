package tn.esprit.autoloc.autolocapi.web.dto;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class VehicleEquipementResponseDTO {
 private Long vehicleId;
 private Long equipementId;
 private String immatriculation;
 private String libelle;
}


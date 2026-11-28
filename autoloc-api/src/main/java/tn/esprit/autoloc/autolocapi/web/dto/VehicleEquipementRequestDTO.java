package tn.esprit.autoloc.autolocapi.web.dto;
import jakarta.validation.constraints.*; import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class VehicleEquipementRequestDTO {
 @NotNull @Positive private Long vehicleId;
 @NotNull @Positive private Long equipementId;
}


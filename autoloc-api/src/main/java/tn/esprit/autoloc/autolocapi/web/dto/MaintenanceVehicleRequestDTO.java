package tn.esprit.autoloc.autolocapi.web.dto;
import jakarta.validation.constraints.*; import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class MaintenanceVehicleRequestDTO {
 @NotNull @Positive private Long maintenanceId;
 @NotNull @Positive private Long vehicleId;
}


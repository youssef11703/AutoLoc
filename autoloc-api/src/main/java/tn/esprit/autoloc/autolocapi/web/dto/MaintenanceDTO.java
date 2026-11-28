package tn.esprit.autoloc.autolocapi.web.dto;
import jakarta.validation.constraints.*; import lombok.Getter; import lombok.Setter;
import java.time.LocalDate;
@Getter @Setter
public class MaintenanceDTO {
 private Long idMaintenance;
 @NotNull private LocalDate dateDebut;
 private LocalDate dateFin;
 @Size(max=500) private String description;
 private Long vehicleId;
}


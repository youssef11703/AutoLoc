package tn.esprit.autoloc.autolocapi.web.dto;
import jakarta.validation.constraints.*;
import lombok.Getter; import lombok.Setter;
import tn.esprit.autoloc.autolocapi.domain.*;
import java.math.BigDecimal;
@Getter @Setter
public class VehicleDTO {
 private Long idVehicle;
 @NotBlank @Size(max=20) private String immatriculation;
 @NotBlank @Size(max=50) private String marque;
 @NotBlank @Size(max=50) private String modele;
 @NotNull private CategorieVehicule categorie;
 @NotNull @DecimalMin("0.0") private BigDecimal tarifJournalier;
 @NotNull private StatutVehicule statut;
 private Long agenceId;
}


package tn.esprit.autoloc.autolocapi.web.dto;
import jakarta.validation.constraints.*; import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class EquipementDTO {
 private Long idEquipement;
 @NotBlank @Size(max=100) private String libelle;
}


package tn.esprit.autoloc.autolocapi.web.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
@Getter @Setter
public class AgenceDTO {
 private Long idAgence;
 @NotBlank(message="Le nom est obligatoire") @Size(max=100) private String nom;
 @NotBlank(message="La ville est obligatoire") @Size(max=50) private String ville;
 @Size(max=255) private String adresse;
 @Size(max=20) private String telephone;
}


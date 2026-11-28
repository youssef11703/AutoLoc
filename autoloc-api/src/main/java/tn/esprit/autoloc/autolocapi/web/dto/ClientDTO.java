package tn.esprit.autoloc.autolocapi.web.dto;
import jakarta.validation.constraints.*; import lombok.Getter; import lombok.Setter;
import java.time.LocalDate;
@Getter @Setter
public class ClientDTO {
 private Long idClient;
 @NotBlank @Size(max=50) private String nom;
 @NotBlank @Size(max=50) private String prenom;
 @NotBlank @Email @Size(max=100) private String email;
 @Size(max=20) private String telephone;
 @NotBlank @Size(max=30) private String numPermis;
 @NotNull private LocalDate dateInscription;
}


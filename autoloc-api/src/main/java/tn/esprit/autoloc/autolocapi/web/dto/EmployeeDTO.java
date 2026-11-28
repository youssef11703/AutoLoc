package tn.esprit.autoloc.autolocapi.web.dto;
import jakarta.validation.constraints.*; import lombok.Getter; import lombok.Setter;
import tn.esprit.autoloc.autolocapi.domain.RoleEmployee;
@Getter @Setter
public class EmployeeDTO {
 private Long idEmployee;
 @NotBlank @Size(max=50) private String nom;
 @NotBlank @Size(max=50) private String prenom;
 @NotNull private RoleEmployee role;
 private Long agenceId;
}


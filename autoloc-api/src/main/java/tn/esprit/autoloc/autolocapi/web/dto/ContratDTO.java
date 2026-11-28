package tn.esprit.autoloc.autolocapi.web.dto;
import jakarta.validation.constraints.*; import lombok.Getter; import lombok.Setter;
import java.math.BigDecimal; import java.time.LocalDate;
@Getter @Setter
public class ContratDTO {
 private Long idContrat;
 @NotNull private LocalDate dateSignature;
 @NotNull @DecimalMin("0.0") private BigDecimal montantTotal;
 @NotNull private Boolean valide;
 private Long reservationId;
}


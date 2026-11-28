package tn.esprit.autoloc.autolocapi.web.dto;
import jakarta.validation.constraints.*; import lombok.Getter; import lombok.Setter;
import tn.esprit.autoloc.autolocapi.domain.ModePaiement;
import java.math.BigDecimal; import java.time.LocalDate;
@Getter @Setter
public class PaiementDTO {
 private Long idPaiement;
 @NotNull @DecimalMin("0.0") private BigDecimal montant;
 @NotNull private LocalDate datePaiement;
 @NotNull private ModePaiement modePaiement;
 private Long contratId;
}


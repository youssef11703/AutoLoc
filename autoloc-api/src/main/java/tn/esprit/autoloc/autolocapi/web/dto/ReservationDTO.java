package tn.esprit.autoloc.autolocapi.web.dto;
import jakarta.validation.constraints.*; import lombok.Getter; import lombok.Setter;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;
import java.time.LocalDate;
@Getter @Setter
public class ReservationDTO {
 private Long idReservation;
 @NotNull private LocalDate dateDebut;
 @NotNull private LocalDate dateFin;
 @NotNull private StatutReservation statut;
 private Long clientId;
 private Long vehicleId;
}


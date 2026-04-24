package isetmd.tn.pfa.DTO;

import isetmd.tn.pfa.Entity.Vehicle;
import lombok.Data;
import java.time.LocalDate;

@Data
public class EmployeVehicleDTO {
    private Long id;
    private String immatriculation;
    private String marque;
    private String modele;
    private String proprietaire;
    private LocalDate dateAjout;
    private String statut;

    public EmployeVehicleDTO(Vehicle vehicle) {
        this.id = vehicle.getId();
        this.immatriculation = vehicle.getImmatriculation();
        this.marque = vehicle.getMarque();
        this.modele = vehicle.getModel();

        this.dateAjout = LocalDate.from(vehicle.getDateAjout());
        this.statut = vehicle.getStatut();
    }
}

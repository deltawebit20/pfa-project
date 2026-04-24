package isetmd.tn.pfa.DTO;

import isetmd.tn.pfa.Entity.Reservation;
import lombok.Data;
import java.time.LocalDate;

@Data
public class EmployeReservationDTO {
    private Long id;
    private String utilisateur;
    private String vehicule;
    private LocalDate debut;
    private LocalDate fin;
    private String statut;

    // Nouveaux champs pour compatibilité avec différentes versions du frontend
    private String vehicleName;
    private VehicleDTO vehicle; 

    @Data
    public static class VehicleDTO {
        private Long id;
        private String name;
        private String marque;
        private String modele;
    }

    public EmployeReservationDTO(Reservation r) {
        this.id = r.getId();
        if (r.getUser() != null) {
            this.utilisateur = r.getUser().getFirstName() + " " + r.getUser().getLastName();
        } else {
            this.utilisateur = "Inconnu";
        }

        if (r.getVehicle() != null) {
            String markModel = (r.getVehicle().getMarque() != null ? r.getVehicle().getMarque() : "") + " "
                    + (r.getVehicle().getModel() != null ? r.getVehicle().getModel() : "");
            
            String vName = r.getVehicle().getModel();
            if (vName == null || vName.trim().isEmpty()) {
                vName = markModel.trim().isEmpty() ? "Véhicule (ID: " + r.getVehicle().getId() + ")" : markModel.trim();
            } else if (markModel.trim().isEmpty()) {
                vName = vName.trim();
            } else {
                vName = markModel.trim() + " (" + vName.trim() + ")";
            }
            
            this.vehicule = vName;
            this.vehicleName = vName;
            
            this.vehicle = new VehicleDTO();
            this.vehicle.setId(r.getVehicle().getId());
            this.vehicle.setName(r.getVehicle().getModel());
            this.vehicle.setMarque(r.getVehicle().getMarque());

        } else {
            this.vehicule = "Inconnu";
            this.vehicleName = "Inconnu";
            this.vehicle = null;
        }

        this.debut = r.getStartDate();
        this.fin = r.getEndDate();
        this.statut = r.getStatus() != null ? r.getStatus().name() : "Inconnu";
    }
}

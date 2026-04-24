package isetmd.tn.pfa.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "parking_slots")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParkingSlot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private int etage;
    private String statut; // "Libre", "Occupe", "Maintenance"

    @OneToOne
    @JoinColumn(name = "vehicle_id") // Crée une colonne de jointure
    private Vehicle vehicule;
}
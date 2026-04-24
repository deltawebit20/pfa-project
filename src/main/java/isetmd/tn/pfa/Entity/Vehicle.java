package isetmd.tn.pfa.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "vehicles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;          // Correspond exactement à ta colonne 'model'
    private String immatriculation;
    private String marque;
    private String category;
    private String fuel;
    private String transmission;
    private String power;
    private String statut;

    private Double price;
    private Integer capacity;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] image;

    @CreationTimestamp
    @Column(name = "date_ajout", updatable = false)
    private LocalDateTime dateAjout;
}
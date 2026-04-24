package isetmd.tn.pfa.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;

@Setter
@Getter
@Entity
@Table(name = "reservations")
public class Reservation {

    // --- SETTERS ---
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nouveaux setters
    // ==========================================
    // --- NOUVEAUX CHAMPS LISSAJOUS ---
    // ==========================================
    @Column(name = "telephone")
    private String telephone;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "date_permis")
    private LocalDate datePermis;
    // ==========================================

    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    @Column(name = "total_price")
    private Double totalPrice;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id")
    @JsonBackReference
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    public enum Status { PENDING, CONFIRMED, CANCELLED }

    // --- CONSTRUCTOR ---
    public Reservation() {
    }

}
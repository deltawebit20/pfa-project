package isetmd.tn.pfa.Controller;

import isetmd.tn.pfa.Entity.Reservation;
import isetmd.tn.pfa.Entity.User;
import isetmd.tn.pfa.Entity.Vehicle;
import isetmd.tn.pfa.Repository.ReservationRepository;
import isetmd.tn.pfa.Repository.UserRepository;
import isetmd.tn.pfa.Repository.VehicleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.temporal.ChronoUnit;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "http://localhost:4200")
public class ReservationController {
    private final ReservationRepository repo;
    private final VehicleRepository vehicleRepo;
    private final UserRepository userRepo;

    public ReservationController(ReservationRepository repo, VehicleRepository vehicleRepo, UserRepository userRepo) {
        this.repo = repo;
        this.vehicleRepo = vehicleRepo;
        this.userRepo = userRepo;
    }

    @PostMapping ("/add")
    public ResponseEntity<Reservation> create(@RequestBody Reservation payload) {
        if (payload.getVehicle() == null || payload.getVehicle().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Vehicle id is required");
        }
        if (payload.getUser() == null || payload.getUser().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User id is required");
        }
        if (payload.getStartDate() == null || payload.getEndDate() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Start date and end date are required");
        }

        Vehicle v = vehicleRepo.findById(payload.getVehicle().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicle not found"));
        User user = userRepo.findById(payload.getUser().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (payload.getEndDate().isBefore(payload.getStartDate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "End date must be after start date");
        }

        boolean busy = repo.existsByVehicleIdAndStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                v.getId(), List.of(Reservation.Status.PENDING, Reservation.Status.CONFIRMED), payload.getEndDate(), payload.getStartDate());
        if (busy) throw new ResponseStatusException(HttpStatus.CONFLICT, "Vehicle already reserved on this range");

        long days = ChronoUnit.DAYS.between(payload.getStartDate(), payload.getEndDate());
        payload.setTotalPrice(v.getPrice() * Math.max(1, days));
        payload.setVehicle(v);
        payload.setUser(user);
        return ResponseEntity.ok(repo.save(payload));
    }

    // --- NOUVELLE ROUTE POUR RÉCUPÉRER L'HISTORIQUE D'UN USER ---
    @GetMapping("/user/{userId}")
    public List<Reservation> byUser(@PathVariable Long userId) {
        return repo.findByUserId(userId);
    }

    @GetMapping
    public List<Reservation> all() { return repo.findAll(); }

    @GetMapping("/vehicle/{vehicleId}")
    public List<Reservation> byVehicle(@PathVariable Long vehicleId) { return repo.findByVehicleId(vehicleId); }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Reservation> updateStatus(@PathVariable Long id, @RequestParam Reservation.Status status) {
        return repo.findById(id).map(r -> { r.setStatus(status); return ResponseEntity.ok(repo.save(r)); })
                .orElse(ResponseEntity.notFound().build());
    }

    // --- SUPPRIMER UNE RÉSERVATION ---
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReservation(@PathVariable Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}

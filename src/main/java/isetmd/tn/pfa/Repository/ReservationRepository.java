package isetmd.tn.pfa.Repository;

import isetmd.tn.pfa.Entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByVehicleId(Long vehicleId);
    List<Reservation> findByUserId(Long userId);
    boolean existsByVehicleIdAndStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            Long vehicleId, Collection<Reservation.Status> statuses, LocalDate start, LocalDate end);

}

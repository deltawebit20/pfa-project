package isetmd.tn.pfa.Repository;

import isetmd.tn.pfa.Entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // Exemple à mettre dans ton VehicleRepository.java :
    @Query("SELECT v FROM Vehicle v WHERE v.id NOT IN " +
            "(SELECT r.vehicle.id FROM Reservation r WHERE " +
            "(r.startDate <= :endDate AND r.endDate >= :startDate) AND r.status != 'REFUSED')")
    List<Vehicle> findAvailableVehicles(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}
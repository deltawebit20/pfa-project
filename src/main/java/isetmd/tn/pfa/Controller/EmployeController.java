package isetmd.tn.pfa.Controller;

import isetmd.tn.pfa.DTO.EmployeReservationDTO;
import isetmd.tn.pfa.DTO.EmployeUserDTO;
import isetmd.tn.pfa.DTO.EmployeVehicleDTO;
import isetmd.tn.pfa.Entity.ParkingSlot;
import isetmd.tn.pfa.Repository.ParkingSlotRepository;
import isetmd.tn.pfa.Repository.ReservationRepository;
import isetmd.tn.pfa.Repository.UserRepository;
import isetmd.tn.pfa.Repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/employe")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private ParkingSlotRepository parkingSlotRepository;

    @GetMapping("/users")
    public List<EmployeUserDTO> getClients() {
        return userRepository.findAll().stream()
                .map(EmployeUserDTO::new)
                .collect(Collectors.toList());
    }

    @GetMapping("/vehicles")
    public List<EmployeVehicleDTO> getVehicles() {
        return vehicleRepository.findAll().stream()
                .map(EmployeVehicleDTO::new)
                .collect(Collectors.toList());
    }

    @GetMapping("/reservations")
    public List<EmployeReservationDTO> getReservations() {
        return reservationRepository.findAll().stream()
                .map(EmployeReservationDTO::new)
                .collect(Collectors.toList());
    }

    @GetMapping("/parking")
    public List<ParkingSlot> getParkingSlots() {
        // Le modèle ParkingSlot est déjà compatible avec le frontend HTML
        return parkingSlotRepository.findAll();
    }
}

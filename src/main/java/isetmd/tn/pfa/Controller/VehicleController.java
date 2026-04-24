package isetmd.tn.pfa.Controller;

import isetmd.tn.pfa.Entity.Vehicle;
import isetmd.tn.pfa.Repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "http://localhost:4200")
public class VehicleController {

    @Autowired
    private VehicleRepository vehicleRepository;

    // --- AJOUTER ---
    @PostMapping(value = "/add", consumes = "multipart/form-data")
    public ResponseEntity<Vehicle> addVehicle(
            @RequestPart("vehicle") Vehicle vehicle,
            @RequestPart(name = "image", required = false) MultipartFile image
    ) throws IOException {
        if (image != null && !image.isEmpty()) {
            vehicle.setImage(image.getBytes());
        }
        return ResponseEntity.ok(vehicleRepository.save(vehicle));
    }

    // --- LISTE ---
    @GetMapping("/all")
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // --- MODIFIER ---
    @PutMapping(value = "/update/{id}", consumes = "multipart/form-data")
    public ResponseEntity<?> updateVehicle(
            @PathVariable Long id,
            @RequestPart("vehicle") Vehicle newData, // Renommé en "vehicle" pour être plus standard
            @RequestPart(name = "image", required = false) MultipartFile image
    ) {
        return vehicleRepository.findById(id).map(vehicleExisting -> {
            // Copy properties
            vehicleExisting.setModel(newData.getModel());
            vehicleExisting.setCategory(newData.getCategory());
            vehicleExisting.setPrice(newData.getPrice());
            vehicleExisting.setCapacity(newData.getCapacity());
            vehicleExisting.setPower(newData.getPower());
            vehicleExisting.setFuel(newData.getFuel());
            vehicleExisting.setTransmission(newData.getTransmission());

            if (image != null && !image.isEmpty()) {
                try {
                    vehicleExisting.setImage(image.getBytes());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return ResponseEntity.ok(vehicleRepository.save(vehicleExisting));
        }).orElse(ResponseEntity.notFound().build());
    }

    // --- SUPPRIMER ---
    @DeleteMapping("/delete/{id}")
    public void deleteVehicle(@PathVariable Long id) {
        vehicleRepository.deleteById(id);
    }

    @GetMapping("/available")
    public List<Vehicle> getAvailableVehicles(
            @RequestParam("start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam("end") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {

        return vehicleRepository.findAvailableVehicles(start, end);
    }
}
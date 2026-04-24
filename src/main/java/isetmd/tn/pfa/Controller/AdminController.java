package isetmd.tn.pfa.Controller;

import isetmd.tn.pfa.Entity.Category;
import isetmd.tn.pfa.Entity.ParkingSlot;
import isetmd.tn.pfa.Entity.User;
import isetmd.tn.pfa.Repository.CategoryRepository;
import isetmd.tn.pfa.Repository.ParkingSlotRepository;
import isetmd.tn.pfa.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:4200", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS}) // Autorise Angular
public class AdminController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private ParkingSlotRepository parkingRepository;
    // 1. Lister tous les utilisateurs
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 2. Ajouter un utilisateur (POST)
    @PostMapping("/users/add")
    public User createUser(@RequestBody User user) {
        // Optionnel : tu peux encoder le password ici si tu as Spring Security
        return userRepository.save(user);
    }

    // 3. Modifier une catégorie (PUT)
    @PutMapping("/categories/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id, @RequestBody Category categoryDetails) {
        return categoryRepository.findById(id)
                .map(category -> {
                    category.setNom(categoryDetails.getNom());
                    category.setDescription(categoryDetails.getDescription());
                    category.setPrix(categoryDetails.getPrix());

                    Category updatedCategory = categoryRepository.save(category);
                    return ResponseEntity.ok(updatedCategory);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. Supprimer une catégorie (DELETE)
    @DeleteMapping("/categories/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        return categoryRepository.findById(id)
                .map(category -> {
                    categoryRepository.delete(category);
                    return ResponseEntity.ok().build(); // Renvoie un succès 200 OK
                })
                .orElse(ResponseEntity.notFound().build()); // Renvoie 404 si l'ID n'existe pas
    }

    // 4. Supprimer un utilisateur (DELETE)
    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(user -> {
                    userRepository.delete(user);
                    return ResponseEntity.ok().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/categories")
    public List<Category> getCats() { return categoryRepository.findAll(); }

    @PostMapping("/categories/add")
    public Category addCat(@RequestBody Category cat) { return categoryRepository.save(cat); }

    // --- API PARKING ---
    @GetMapping("/parking")
    public List<ParkingSlot> getSlots() { return parkingRepository.findAll(); }

    @PutMapping("/parking/{id}")
    public ResponseEntity<ParkingSlot> updateSlot(@PathVariable Long id, @RequestBody ParkingSlot details) {
        return parkingRepository.findById(id).map(slot -> {
            slot.setStatut(details.getStatut());
            return ResponseEntity.ok(parkingRepository.save(slot));
        }).orElse(ResponseEntity.notFound().build());
    }
}
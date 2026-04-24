package isetmd.tn.pfa.Controller;


import isetmd.tn.pfa.Entity.User;
import isetmd.tn.pfa.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users") // Préfixe qui correspond à ton apiUrl Angular
@CrossOrigin(origins = "http://localhost:4200") // Autorise Angular à appeler l'API
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // 1. Inscription (Register)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email déjà utilisé !");
        }
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }

    // 2. Connexion (Login)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginData) {
        String email = loginData.get("login"); // Correspond à "login: email" dans ton TS
        String password = loginData.get("password");

        return userRepository.findByEmail(email)
                .filter(u -> u.getPassword().equals(password)) // Vérification simple
                .map(u -> ResponseEntity.ok(u))
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
    }

    // 3. Vérification d'email (Check)
    @GetMapping("/check-email/{email}")
    public ResponseEntity<Boolean> checkEmailExists(@PathVariable String email) {
        boolean exists = userRepository.existsByEmail(email);
        return ResponseEntity.ok(exists);
    }
}
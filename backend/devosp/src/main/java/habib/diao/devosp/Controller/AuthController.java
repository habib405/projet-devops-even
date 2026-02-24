package habib.diao.devosp.Controller;

import habib.diao.devosp.Entity.User;
import habib.diao.devosp.Repository.UserRepository;
import habib.diao.devosp.Security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private JwtUtils jwtUtils;

    // Ajout des dépendances manquantes pour l'inscription
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    // 1. LA CONNEXION (Ce que tu avais déjà)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.get("email"), request.get("password"))
        );
        // Génération du token sécurisé pour Habib
        String token = jwtUtils.generateToken(request.get("email"));
        return ResponseEntity.ok(Map.of("token", token));
    }

    // 2. L'INSCRIPTION (La pièce manquante !)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        // Vérifier si l'utilisateur existe déjà
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Cet email est déjà utilisé.");
        }

        // Encoder le mot de passe (Indispensable pour Spring Security)
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Gérer le rôle proprement
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("ROLE_USER");
        } else if (!user.getRole().startsWith("ROLE_")) {
            user.setRole("ROLE_" + user.getRole().toUpperCase());
        }

        // Sauvegarder dans PostgreSQL
        userRepository.save(user);

        return ResponseEntity.ok(Map.of("message", "Utilisateur créé avec succès !"));
    }
}
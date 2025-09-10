package com.example.SecurityForApis.Controller;


import com.example.SecurityForApis.DTO.AuthRequest;
import com.example.SecurityForApis.Entity.User;
import com.example.SecurityForApis.Repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public UserController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody AuthRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity
                    .badRequest()
                    .body("User already exists: " + request.getUsername());
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRoles()); // default role

        userRepository.save(user);

        return ResponseEntity.ok("User registered successfully: " + request.getUsername());
    }

    /*@PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        if (authentication.isAuthenticated()) {
            return "Login successful for user: " + request.getUsername();
        } else {
            return "Invalid credentials!";
        }
    }*/

    // Secured endpoints
    @GetMapping("/user/hello")
    public String userHello() {
        return "Hello USER, you are authenticated!";
    }

    @GetMapping("/admin/hello")
    public String adminHello() {
        return "Hello ADMIN, you are authenticated!";
    }
}

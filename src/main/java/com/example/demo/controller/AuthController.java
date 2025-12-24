package com.example.demo.controller;

import com.example.demo.DTO.LoginDTO;
import com.example.demo.DTO.LoginResponseDTO;
import com.example.demo.DTO.RegistrazioneDTO;
import com.example.demo.entity.Ruolo;
import com.example.demo.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*") // Cruciale per permettere le richieste da Angular
public class AuthController {

    @Autowired
    private AuthService authService;
        // * Endpoint per la registrazione di un nuovo utente.

        @PostMapping("/registrazione")
        public ResponseEntity<?> registra(@RequestBody RegistrazioneDTO registrazioneDTO) { // 🔥 CORREZIONE QUI
            try {
                // Chiamata al service con il DTO corretto
                authService.registra(registrazioneDTO);
                return ResponseEntity.status(HttpStatus.CREATED).body("Utente registrato con successo.");
            } catch (RuntimeException e) {
                return ResponseEntity.badRequest().body(e.getMessage());
            }
        }

        /**
         * Endpoint per il login.
         */
        @PostMapping("/login")
        public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginDTO loginDTO) {
            try {
                LoginResponseDTO responseDTO = authService.login(loginDTO);
                return ResponseEntity.ok(responseDTO);
            } catch (RuntimeException e) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }
        }


    /**
     * GET /auth/check-admin - Verifica l'accesso per il ruolo ADMIN
     */
    @GetMapping("/check-admin")
    public ResponseEntity<String> checkAdmin(@RequestParam String email) {
        authService.checkRuolo(email, Ruolo.ADMIN);
        return ResponseEntity.ok("Accesso admin verificato");
    }

    /**
     * GET /auth/check-cliente - Verifica l'accesso per il ruolo CLIENTE
     */
    @GetMapping("/check-cliente")
    public ResponseEntity<String> checkCliente(@RequestParam String email) {
        authService.checkRuolo(email, Ruolo.CLIENTE);
        return ResponseEntity.ok("Accesso cliente verificato");
    }
}
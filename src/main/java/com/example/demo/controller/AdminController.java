package com.example.demo.controller;

import com.example.demo.DTO.OrdineDTO;
import com.example.demo.DTO.ProdottoDTO;
import com.example.demo.DTO.StoricoAdminViewDTO;
import com.example.demo.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/admin")
@Slf4j
@CrossOrigin("*")
public class AdminController {


    @Autowired
    private ProdottoService prodottoService;
    @Autowired
    private AuthService authService;
    @Autowired
    private OrdineService ordineService;
    @Autowired
    private UtenteService utenteService;
    @Autowired
    private JwtService jwtService;


    @PutMapping("/modificaProdotto/{id}")
    public ResponseEntity<?> modificaProdotto(
            @RequestHeader("Authorization") String token,
            @PathVariable Integer id,
            @RequestBody ProdottoDTO prodottoDTO) {
        if (!jwtService.isValid(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Token non valido");
        }
        String ruolo = jwtService.getRoleFromToken(token);
        if (!"ADMIN".equals(ruolo)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Accesso riservato agli admin");
        }

        try {
            ProdottoDTO prodottoModificato = prodottoService.modificaProdotto(id, prodottoDTO);
            return ResponseEntity.ok(prodottoModificato);

        } catch (RuntimeException exception) {
            log.error("Errore durante la modifica del prodotto", exception);
            return ResponseEntity.badRequest().build();

        } catch (Exception e) {
            log.error("Errore interno del server", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/aggiungiProdotto")
    public ResponseEntity<?> aggiungiProdotto(
            @RequestHeader("Authorization") String token,
            @RequestBody ProdottoDTO prodottoDTO) {
        if (!jwtService.isValid(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Token non valido ");
        }
        String ruolo = jwtService.getRoleFromToken(token);
        if (!"ADMIN".equals(ruolo)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Accesso riservato agli admin");
        }

        try {
            ProdottoDTO prodottoSalvato = prodottoService.aggiungiProdotto(prodottoDTO);
            return ResponseEntity.ok(prodottoSalvato);

        } catch (RuntimeException exception) {
            log.error("Errore nell’aggiunta del prodotto", exception);
            return ResponseEntity.badRequest().build(); // 400 Bad Request

        } catch (Exception e) {
            log.error("Errore interno del server", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); // 500
        }
    }

    //  •   DELETE /admin/cancellaProdotto{id} -> per cancellare un prodotto
    @DeleteMapping("/cancellaProdotto/{id}")
    public ResponseEntity<?> cancellaProdotto(
            @RequestHeader("Authorization") String token,
            @PathVariable Integer id){
    if (!jwtService.isValid(token)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Token non valido");
            }
                String ruolo = jwtService.getRoleFromToken(token);
                if (!"ADMIN".equals(ruolo)) {
                    return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Accesso riservato agli admin");
                }

                try {
            prodottoService.cancellaProdotto(id);
            return ResponseEntity.noContent().build(); // 204 No Content

        } catch (RuntimeException exception) {
            log.error("Errore nella cancellazione del prodotto", exception);
            return ResponseEntity.badRequest().build(); // 400 Bad Request

        } catch (Exception e) {
            log.error("Errore interno del server", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); // 500
        }
    }


    //	•	GET /admin/elencaOrdini → tutti gli ordini
    @GetMapping("/elencaOrdini")
    public ResponseEntity<?> elencaOrdini(@RequestHeader("Authorization") String token) {

        // 1. Controlli di Sicurezza (JWT)
        if (!jwtService.isValid(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Token non valido");
        }
        String ruolo = jwtService.getRoleFromToken(token);
        if (!"ADMIN".equals(ruolo)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Accesso riservato agli admin");
        }

        // 2. Logica del Servizio
        try {
            // 🔥 CHIAMATA CORRETTA: Chiamiamo il metodo arricchito per l'Admin
            List<StoricoAdminViewDTO> listaOrdiniArricchita = ordineService.mappaRigheOrdiniPerAdmin();

            // 3. Risposta
            return ResponseEntity.ok(listaOrdiniArricchita);

        } catch (RuntimeException exception) {
            // Loggare l'errore per il debug
            System.err.println("Errore durante il recupero degli ordini: " + exception.getMessage());
            return ResponseEntity.badRequest().body(exception.getMessage());
        } catch (Exception e) {
            System.err.println("Errore interno del server: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

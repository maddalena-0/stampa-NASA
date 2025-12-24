package com.example.demo.controller;

import com.example.demo.DTO.OrdineDTO;
import com.example.demo.DTO.ProdottoDTO;
import com.example.demo.DTO.UtenteDTO;
import com.example.demo.entity.StatoOrdine;
import com.example.demo.service.JwtService;
import com.example.demo.service.OrdineService;
import com.example.demo.service.ProdottoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/cliente")
@CrossOrigin("*")
@Slf4j
public class ClienteController {

    @Autowired
    private ProdottoService prodottoService;
    @Autowired
    private OrdineService ordineService;
    @Autowired
    private JwtService jwtService;

    //		GET /cliente/ordini/{idUtente} → lista ordini dell’utente
    @GetMapping("/elencaOrdini/{idUtente}")
    public ResponseEntity<?> storicoOrdiniUtente(
            @RequestHeader("Authorization") String token,
            @PathVariable Integer idUtente) {
        if (!jwtService.isValid(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Token negato");
        }
        String ruolo = jwtService.getRoleFromToken(token);
        if (!"CLIENTE".equals(ruolo)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Accesso negato: solo clienti");
        }
        try {
            List<OrdineDTO> listaTuttiOrdini = ordineService.elencaOrdiniPerUtente(idUtente);
            return ResponseEntity.ok(listaTuttiOrdini);
        } catch (RuntimeException exception) {
            log.error("Errore durante il recupero dei Ordini ", exception);
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            log.error("Errore interno del server", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @GetMapping("/dettaglioOrdine/{id}")
    public ResponseEntity<?> dettaglioOrdine(
            @RequestHeader("Authorization") String token,
            @PathVariable Integer id) {
        if (!jwtService.isValid(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Token negato");
        }
        String ruolo = jwtService.getRoleFromToken(token);
        if (!"CLIENTE".equals(ruolo)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Accesso negato: solo clienti");
        }
        try {
            OrdineDTO ordineDettagliato = ordineService.dettaglioOrdine(id);
            return ResponseEntity.ok(ordineDettagliato);
        } catch (RuntimeException exception) {
            log.error("Errore durante il recupero del dettaglio ordine", exception);
            return ResponseEntity.badRequest().build(); // 400
        } catch (Exception e) {
            log.error("Errore interno del server", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); // 500
        }
    }

//   •	POST /cliente/creaOrdine → crea ordine
    @PostMapping("/creaOrdine")
    public ResponseEntity<?> creaOrdine(
            @RequestHeader("Authorization") String token,
            @RequestBody OrdineDTO ordineDTO) {
        if (!jwtService.isValid(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Accesso negato: token non valido");
        }
        String ruolo = jwtService.getRoleFromToken(token);
        if (!"CLIENTE".equals(ruolo)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Accesso negato: solo clienti");
        }
        try {
            OrdineDTO ordineSalvato = ordineService.creaOrdine(ordineDTO);
            return ResponseEntity.ok(ordineSalvato);

        } catch (RuntimeException exception) {
            log.error("Errore nell’aggiunta dell’ordine", exception);
            return ResponseEntity.badRequest().build();

        } catch (Exception e) {
            log.error("Errore interno del server", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    //	•	PUT /cliente/annullaOrdine/{id} → annulla ordine (cambia status a ANNULLATO)
    @PutMapping("annullaOrdine/{id}")
    public ResponseEntity<?> annullaOrdine(
            @RequestHeader("Authorization") String token,
            @PathVariable Integer id) {
        try {
            if (!jwtService.isValid(token)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Accesso negato: token non valido");
            }
            String ruolo = jwtService.getRoleFromToken(token);
            if (!"CLIENTE".equals(ruolo)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Accesso negato: solo clienti");
            }
            OrdineDTO annullaOrdine = ordineService.annullaOrdineByStatus(id);
            return ResponseEntity.ok(annullaOrdine);
        } catch (RuntimeException exception) {
            log.error("Errore durante annullamento del ordine", exception);
            return ResponseEntity.badRequest().build(); // 400
        } catch (Exception e) {
            log.error("Errore interno del server", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); // 500
        }
    }
}






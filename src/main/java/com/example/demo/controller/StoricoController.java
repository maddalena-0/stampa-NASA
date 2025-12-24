package com.example.demo.controller;

import com.example.demo.DTO.OrdineDTO;
import com.example.demo.service.StoricoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/storico")
@RequiredArgsConstructor
public class StoricoController {

    private final StoricoService storicoService;

    @GetMapping("/utente/{idUtente}")
    public ResponseEntity<?> getStoricoUtente(@PathVariable Integer idUtente) {
        try {
            List<OrdineDTO> storicoUtente = storicoService.getStoricoUtente(idUtente);
            return ResponseEntity.ok(storicoUtente);
        } catch (RuntimeException e) {
            log.error("Errore nel recupero dello storico per utente {}", idUtente, e);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            log.error("Errore interno del server", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/ordini")
    public ResponseEntity<?> getStoricoCompleto() {
        try {
            List<OrdineDTO> storico = storicoService.getStoricoCompleto();
            return ResponseEntity.ok(storico);
        } catch (Exception e) {
            log.error("Errore nel recupero dello storico completo", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
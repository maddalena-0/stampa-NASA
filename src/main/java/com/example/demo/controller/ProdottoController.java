package com.example.demo.controller;

import com.example.demo.DTO.ProdottoDTO;
import com.example.demo.service.ProdottoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@RestController
@RequestMapping("/api/prodotti") // Endpoint pubblico, accessibile a tutti
public class ProdottoController {

    private static final Logger log = LoggerFactory.getLogger(ProdottoController.class);

    @Autowired
    private ProdottoService prodottoService;

    /**
     * Endpoint PUBBLICO per visualizzare tutti i prodotti disponibili.
     * NON richiede TOKEN di autorizzazione.
     */
    @GetMapping("/elenca") // Rinominiamo l'endpoint per evitare conflitti, es. /api/prodotti/elenca
    public ResponseEntity<?> elencaProdotti() {
        // NESSUN controllo del token o del ruolo qui!

        try {
            List<ProdottoDTO> listaTuttiProdotti = prodottoService.elencaProdotti();
            return ResponseEntity.ok(listaTuttiProdotti);
        } catch (RuntimeException exception) {
            log.error("Errore durante il recupero dei prodotti", exception);
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            log.error("Errore interno del server", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

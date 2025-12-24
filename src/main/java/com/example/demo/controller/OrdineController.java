package com.example.demo.controller;

import com.example.demo.DTO.OrdineDTO;
import com.example.demo.service.OrdineService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ordini")
@CrossOrigin("*")
@Slf4j
public class OrdineController {

    @Autowired
    private OrdineService ordineService;



    //	•	GET /cliente/ordini/{idUtente} → lista ordini dell’utente
    @PutMapping("/modificaOrdine/{id}")
    public ResponseEntity<String> modificaOrdine(@PathVariable Integer id, @RequestBody OrdineDTO ordineDTO) {
        ordineService.modificaOrdine(id, ordineDTO);
        return ResponseEntity.ok("Ordine modificato");
    }

  // •	PUT /cliente/annullaOrdine/{id} → annulla ordine
//    @PutMapping("/annullaOrdine/{id}")
//    public ResponseEntity<String> annullaOrdine(@PathVariable Integer id) {
//        ordineService.annullaOrdine(id);
//        return ResponseEntity.ok("Ordine annullato correttamente");
//    }
}

package com.example.demo.service;

import com.example.demo.DTO.OrdineDTO;
import com.example.demo.entity.Ordine;
import com.example.demo.repository.OrdineRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StoricoService {

        private OrdineRepository ordineRepository;

        // Storico di un singolo utente
        public List<OrdineDTO> getStoricoUtente(Integer idUtente) {
            List<Ordine> ordini = ordineRepository.findByUtente(idUtente);
            if (ordini.isEmpty()) {
                throw new RuntimeException("Nessun ordine trovato per l'utente con ID: " + idUtente);
            }

            List<OrdineDTO> listaDto = new ArrayList<>();
            for (Ordine ordine : ordini) {
                listaDto.add(OrdineDTO.builder()
                        .idOrdine(ordine.getIdOrdine())
                        .totale(ordine.getTotale())
                        .metodoPagamento(ordine.getMetodoPagamento())
                        .statoOrdine(ordine.getStatus())
                        .idCliente(ordine.getUtente().getIdUtente())
                        .build());
            }
            return listaDto;
        }

        // Storico completo (solo admin)
        public List<OrdineDTO> getStoricoCompleto() {
            List<Ordine> ordini = ordineRepository.findAll();
            List<OrdineDTO> listaDto = new ArrayList<>();

            for (Ordine ordine : ordini) {
                listaDto.add(OrdineDTO.builder()
                        .idOrdine(ordine.getIdOrdine())
                        .totale(ordine.getTotale())
                        .metodoPagamento(ordine.getMetodoPagamento())
                        .statoOrdine(ordine.getStatus())
                        .idCliente(ordine.getUtente().getIdUtente())
                        .build());
            }
            return listaDto;
        }
    }



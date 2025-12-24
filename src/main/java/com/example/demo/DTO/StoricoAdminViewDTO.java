package com.example.demo.DTO;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StoricoAdminViewDTO {
    // Campi Base
    private Integer idStorico;
    private Integer quantita;
    private LocalDateTime dataOrdine;
    private OrdineDTO ordine;
    // Campi Annidati (Oggetti DTO Arricchiti)
    private ProdottoDTO prodotto;
    private UtenteDTO cliente; // Il cliente/utente è chiamato 'cliente' qui


}

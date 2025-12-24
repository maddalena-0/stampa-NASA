package com.example.demo.DTO;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UtenteDTO {
    private Integer idUtente;
    private String nome;
    private String cognome;
    private String email;
    private Integer nrTelefono;
    private String indirizzo;
    private String ruolo;
}
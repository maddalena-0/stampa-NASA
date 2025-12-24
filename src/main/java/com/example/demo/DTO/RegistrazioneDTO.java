package com.example.demo.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegistrazioneDTO {
    private String token;
    private  String ruolo;
    private String email;
    private String nome;
    private String cognome;
    private String password;
}

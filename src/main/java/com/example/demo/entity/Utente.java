package com.example.demo.entity;
import com.example.demo.DTO.ProdottoDTO;
import com.example.demo.DTO.UtenteDTO;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "utente")
public class Utente {
    @Id
    @Column (name = "id_utente")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUtente;

    @Column( name ="email", unique = true, nullable = false)
    private String email;

    @Column( name= "password",nullable = false)
    private String password;

    @Column( name = "nome",nullable = false)
    private String nome;

    @Column( name="cognome")
    private String cognome;

    @Column(name = "nr_telefono")
    private Integer nrTelefono;

    @Column(name = "indirizzo")
    private String indirizzo;

    @Enumerated(EnumType.STRING)
    @Column(name = "ruolo")
    private Ruolo ruolo;

    public UtenteDTO toDTO() {
        return UtenteDTO.builder()
                .idUtente(this.idUtente)
                .nome(this.nome)
                .cognome(this.cognome)
                //CORREZIONE: CONVERTIRE L'ENUM IN STRINGA
                .ruolo(this.ruolo.name())
                .build();
    }
}


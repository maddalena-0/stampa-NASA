package com.example.demo.entity;
import com.example.demo.DTO.OrdineDTO;
import com.example.demo.DTO.ProdottoDTO;
import jakarta.persistence.*;
        import lombok.*;
        import java.time.LocalDateTime;

@Entity
@Table(name = "Ordine")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ordine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ordine")
    private Integer idOrdine;

    @Column(name = "data_ordine")
    private LocalDateTime dataOrdine;

    @Column(name = "totale", nullable = false)
    private Double totale;

    @Column(name = "metodo_pagamento", nullable = false, length = 50)
    private String metodoPagamento;

    @Column(name = "pagamento_alla_consegna")
    private String pagamentoAllaConsegna;

    @ManyToOne
    @JoinColumn(name = "fk_utente", referencedColumnName = "id_utente")
    private Utente utente;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StatoOrdine status;
    public OrdineDTO toDTO() {
        return OrdineDTO.builder()
                .idOrdine(this.idOrdine)
                .totale(this.totale)
                .metodoPagamento(this.metodoPagamento)
                .idCliente(this.utente.getIdUtente())
                .status(this.getStatus())
                .build();
    }
}

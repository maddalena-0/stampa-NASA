package com.example.demo.DTO;
        import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProdottoDTO {
    private Integer idProdotto;
    private String nome;
    private String descrizione;
    private Double prezzo;
    private String imgUrl;
    private Integer disponibilita;
    private Double misure;
    private String token;
}
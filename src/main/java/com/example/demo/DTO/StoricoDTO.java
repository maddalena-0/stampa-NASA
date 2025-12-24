package com.example.demo.DTO;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StoricoDTO {
    private Integer idStorico;
    private OrdineDTO ordineDTO;
    private ProdottoDTO prodottoDTO;
    private Integer quantita;
}

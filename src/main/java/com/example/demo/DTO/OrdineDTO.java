package com.example.demo.DTO;
import com.example.demo.entity.StatoOrdine;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrdineDTO {
    private Integer idOrdine;

    private StatoOrdine statoOrdine;
    private Double totale;
    private String metodoPagamento;
    private Integer idCliente;
    private  StatoOrdine status;
}

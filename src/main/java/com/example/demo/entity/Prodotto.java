package com.example.demo.entity;



import com.example.demo.DTO.ProdottoDTO;
import jakarta.persistence.*;
        import lombok.*;

@Entity
@Table(name = "Prodotti")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prodotto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prodotti")
    private Integer idProdotto;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "descrizione")
    private String descrizione;

    @Column(name = "prezzo", nullable = false)
    private Double prezzo;

    @Column(name = "img_url")
    private String imgUrl;

    @Column(name = "disponibilita")
    private Integer disponibilita;

    @Column(name = "misure")
    private Double misure;
    public ProdottoDTO toDTO() {
        return ProdottoDTO.builder()
                .idProdotto(this.idProdotto)
                .nome(this.nome)
                .descrizione(this.descrizione)
                .prezzo(this.prezzo)
                .imgUrl(this.imgUrl)
                .disponibilita(this.disponibilita)
                .misure(this.misure)
                .build();
    }
}
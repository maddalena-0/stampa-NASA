package com.example.demo.entity;

import jakarta.persistence.*;
        import lombok.*;

@Entity
@Table(name = "Storico")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Storico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_storico")
    private Integer idStorico;

    @ManyToOne
    @JoinColumn(name = "fk_ordine", referencedColumnName = "id_ordine",
            foreignKey = @ForeignKey(name = "FK_Storico_Ordine"))
    private Ordine ordine;

    @ManyToOne
    @JoinColumn(name = "fk_prodotto", referencedColumnName = "id_prodotti",
            foreignKey = @ForeignKey(name = "FK_Storico_Prodotto"))
    private Prodotto prodotto;

    @Column(name = "quantita")
    private Integer quantita;
}

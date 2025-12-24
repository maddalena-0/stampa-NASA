package com.example.demo.service;

import com.example.demo.DTO.ProdottoDTO;
import com.example.demo.entity.Prodotto;
import com.example.demo.repository.ProdottoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class ProdottoService {
    @Autowired
    public ProdottoRepository prodottoRepository;

    public List<ProdottoDTO> elencaProdotti() {
        List<Prodotto> listaProdotti = prodottoRepository.findAll();

        if (listaProdotti.isEmpty()) {
            throw new RuntimeException("Non ci sono prodotti in database");
        }
        List<ProdottoDTO> dtoList = new ArrayList<ProdottoDTO>();
        for (Prodotto prodotto : listaProdotti) {
            ProdottoDTO dto = ProdottoDTO.builder()
                    .idProdotto(prodotto.getIdProdotto())
                    .nome(prodotto.getNome())
                    .descrizione(prodotto.getDescrizione())
                    .prezzo(prodotto.getPrezzo())
                    .imgUrl(prodotto.getImgUrl())
                    .disponibilita(prodotto.getDisponibilita())
                    .misure(prodotto.getMisure())
                    .build();
            dtoList.add(dto);
        }
        return dtoList;
    }

    //endpoint che modifica un prodotto byID.
    public ProdottoDTO modificaProdotto(Integer id, ProdottoDTO prodottoDTO) {
        Prodotto prodotto = prodottoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prodotto non trovato con id: " + id));

        // qui modifico il dto in prodotto
        prodotto.setNome(prodottoDTO.getNome());
        prodotto.setDescrizione(prodottoDTO.getDescrizione());
        prodotto.setPrezzo(prodottoDTO.getPrezzo());
        prodotto.setImgUrl(prodottoDTO.getImgUrl());
        prodotto.setDisponibilita(prodottoDTO.getDisponibilita());
        prodotto.setMisure(prodottoDTO.getMisure());

        // qui salvo il prodotto modificvato in mySql, utlizzando il mettodo .save()
        Prodotto prodottoAggiornato = prodottoRepository.save(prodotto);

        // qui aggiorno il prodotto transfoermarlo in dto...
        return ProdottoDTO.builder()
                .idProdotto(prodottoAggiornato.getIdProdotto())
                .nome(prodottoAggiornato.getNome())
                .descrizione(prodottoAggiornato.getDescrizione())
                .prezzo(prodottoAggiornato.getPrezzo())
                .imgUrl(prodottoAggiornato.getImgUrl())
                .disponibilita(prodottoAggiornato.getDisponibilita())
                .misure(prodottoAggiornato.getMisure())
                .build();
    }



    public void cancellaProdotto(Integer id) {
        Prodotto prodotto = prodottoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prodotto non trovato"));
        prodottoRepository.delete(prodotto);
    }

    public ProdottoDTO aggiungiProdotto(ProdottoDTO prodottoDTO) {
        Prodotto prodotto = Prodotto.builder()
                .nome(prodottoDTO.getNome())
                .descrizione(prodottoDTO.getDescrizione())
                .prezzo(prodottoDTO.getPrezzo())
                .imgUrl(prodottoDTO.getImgUrl())
                .disponibilita(prodottoDTO.getDisponibilita())
                .misure(prodottoDTO.getMisure())
                .build();

        Prodotto prodottoSalvato = prodottoRepository.save(prodotto);

        // Converto l’entità salvata in DTO prima di restituirla
        return ProdottoDTO.builder()
                .idProdotto(prodottoSalvato.getIdProdotto())
                .nome(prodottoSalvato.getNome())
                .descrizione(prodottoSalvato.getDescrizione())
                .prezzo(prodottoSalvato.getPrezzo())
                .imgUrl(prodottoSalvato.getImgUrl())
                .disponibilita(prodottoSalvato.getDisponibilita())
                .misure(prodottoSalvato.getMisure())
                .build();
    }
}






package com.example.demo.repository;

import com.example.demo.entity.Ordine;
import com.example.demo.entity.Storico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StoricoRepository extends JpaRepository<Storico,Integer> {

    List<Storico> findByOrdineUtenteIdUtente(Integer idUtente);
}


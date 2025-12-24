package com.example.demo.repository;
import com.example.demo.entity.Ordine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrdineRepository extends JpaRepository<Ordine,Integer> {
    @Query("SELECT o FROM Ordine o WHERE o.utente.id = :idUtente")
    List<Ordine> findByUtente(Integer idUtente);


}

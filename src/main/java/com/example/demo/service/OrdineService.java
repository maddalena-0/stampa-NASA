package com.example.demo.service;

import com.example.demo.DTO.*;
import com.example.demo.entity.*;
import com.example.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrdineService {

    @Autowired
    private OrdineRepository ordineRepository;
    @Autowired
    private UtenteRepository utenteRepository;
    @Autowired
    private ProdottoRepository prodottoRepository;
    @Autowired
    private StoricoRepository storicoRepository; // Per l'accesso alle righe d'ordine

    // --- METODI CRUD BASE ---

    /**
     * Crea un nuovo ordine e lo salva nel database.
     */
    public OrdineDTO creaOrdine(OrdineDTO ordineDTO) {
        // 1. Validazione/Recupero Utente
        Utente utente = utenteRepository.findById(ordineDTO.getIdCliente()).orElseThrow(()
                -> new RuntimeException("Utente non trovato"));

        // 2. Mappatura DTO -> Entità Ordine
        Ordine ordine = Ordine.builder()
                .dataOrdine(LocalDateTime.now())
                .totale(ordineDTO.getTotale())
                .metodoPagamento(ordineDTO.getMetodoPagamento())
                .utente(utente)
                // Imposta lo stato iniziale (assumo che OrdineDTO lo fornisca o sia CREATO di default)
                .build();

        // 3. Salvataggio e recupero dell'ID generato
        Ordine ordineSalvato = ordineRepository.save(ordine);

        // 4. Mappatura Entità -> DTO di risposta
        return ordineSalvato.toDTO(); // Usiamo il toDTO() creato nell'entità Ordine (che è più semplice)
    }

    /**
     * Modifica i campi Totale e Metodo Pagamento di un ordine esistente.
     */
    public void modificaOrdine(Integer id, OrdineDTO ordineDTO) {
        Ordine ordineDaModificare = ordineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ordine non trovato con ID: " + id));

        // Aggiorna i campi forniti dal DTO
        ordineDaModificare.setTotale(ordineDTO.getTotale());
        ordineDaModificare.setMetodoPagamento(ordineDTO.getMetodoPagamento());
        ordineDaModificare.setDataOrdine(LocalDateTime.now()); // Aggiorna la data modifica

        ordineRepository.save(ordineDaModificare);
    }

    // --- METODI DI VISUALIZZAZIONE E STATO ---

    /**
     * Annulla un ordine solo se lo stato lo permette.
     * (Versione semplificata per il frontend)
     */
    public OrdineDTO annullaOrdineByStatus(Integer id) {
        Ordine ordine = ordineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ordine non trovato con ID: " + id));

        // Assumo che lo status sia gestito da un getter chiamato getStatus()
        if (ordine.getStatus() == StatoOrdine.SPEDITO || ordine.getStatus() == StatoOrdine.IN_CONSEGNA) {
            throw new RuntimeException("Non puoi annullare un ordine già spedito o in consegna.");
        }

        ordine.setStatus(StatoOrdine.ANNULLATO);

        // Salva la modifica e restituisce il DTO aggiornato
        Ordine ordineAggiornato = ordineRepository.save(ordine);
        return ordineAggiornato.toDTO(); // Usiamo il toDTO()
    }

    /**
     * Restituisce il dettaglio di un singolo ordine.
     */
    public OrdineDTO dettaglioOrdine(Integer idOrdine) {
        Ordine ordine = ordineRepository.findById(idOrdine).orElseThrow(()
                -> new RuntimeException("Ordine non trovato con ID: " + idOrdine));

        return ordine.toDTO(); // Usiamo il toDTO()
    }

    /**
     * Elenca tutti gli ordini per un utente specifico.
     */
    public List<OrdineDTO> elencaOrdiniPerUtente(Integer idUtente) {
        // NOTA: Assumo che OrdineRepository abbia un metodo corretto,
        // ad es. findByUtenteIdUtente(Integer idUtente)
        List<Ordine> ordini = ordineRepository.findByUtente(idUtente);

        // Mappiamo la lista di Entità Ordine nella lista di DTO
        return ordini.stream()
                .map(Ordine::toDTO) // Usa il riferimento al metodo toDTO()
                .collect(Collectors.toList());
    }

    // --- METODO SPECIFICO PER ADMIN DASHBOARD (MAPPATURA COMPLESSA) ---

    /**
     * Mappa le righe d'ordine (Storico) in un DTO arricchito per la visualizzazione Admin.
     * Questo è il metodo complesso che fornisce tutti i dettagli annidati ad Angular.
     */
    public List<StoricoAdminViewDTO> mappaRigheOrdiniPerAdmin() {
        // NOTA: Ho rimosso idUtente perché l'admin vede tutti gli ordini (o dovremmo filtrare tutti)
        // Se vuoi filtrare per tutti, dovrai implementare: storicoRepository.findAll();

        List<Storico> righeStorico = storicoRepository.findAll(); // Recupera tutte le righe storiche

        return righeStorico.stream().map(storico -> {

            // Entità Storico contiene già l'Entità Ordine e l'Entità Prodotto (grazie alle join)
            Utente utente = storico.getOrdine().getUtente();

            // Mappatura usando i metodi toDTO() nelle entità
            UtenteDTO utenteDTO = utente.toDTO();
            ProdottoDTO prodottoDTO = storico.getProdotto().toDTO();
            OrdineDTO ordineDTO = storico.getOrdine().toDTO();

            // Costruzione del View DTO ARRICCHITO
            return StoricoAdminViewDTO.builder()
                    .idStorico(storico.getIdStorico())
                    .quantita(storico.getQuantita())

                    // 🔥 CORREZIONE 1: Aggiungere il campo dataOrdine che mancava nel builder
                    .dataOrdine(storico.getOrdine().getDataOrdine())

                    // 🔥 CORREZIONE 2: Manteniamo l'annidamento dell'OrdineDTO
                    .ordine(ordineDTO)

                    // 🔥 CORREZIONE 3: Rimuoviamo la linea 'statoOrdine' perché non è un campo di StoricoAdminViewDTO!
                    // .statoOrdine(storico.getOrdine().getStatus().name()) <--- QUESTA LINEA VA ELIMINATA

                    .prodotto(prodottoDTO)
                    .cliente(utenteDTO)
                    .build();
        }).collect(Collectors.toList());
    }
}
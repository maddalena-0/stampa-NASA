package com.example.demo.service;

import com.example.demo.DTO.LoginDTO;
import com.example.demo.DTO.LoginResponseDTO;
import com.example.demo.DTO.RegistrazioneDTO; // Importa il DTO di risposta corretto
import com.example.demo.entity.Ruolo;
import com.example.demo.entity.Utente;
import com.example.demo.repository.UtenteRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Base64;

@Service
public class AuthService {

    @Autowired
    private UtenteRepository utenteRepository;

    // 🔥 Simuliamo il tuo servizio per la generazione del token (potrebbe essere JwtService o TokenService)
    // Ho aggiunto la tua logica Base64 qui per mantenere tutto in un unico posto.
    // In un progetto reale, questo andrebbe in un servizio separato.

    // Metodo di supporto per generare il token (basato sulla tua logica Base64)
    private String generateToken(Utente utente) {
        String contenuto = utente.getEmail() + ":" + utente.getRuolo().name();
        return Base64.getEncoder().encodeToString(contenuto.getBytes());
    }

    // --- AUTORIZZAZIONE E RUOLI ---

    /**
     * Verifica il ruolo di un utente tramite email.
     */
    public void checkRuolo(String email, Ruolo ruoloRichiesto) {
        Utente utente = utenteRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));

        if (!utente.getRuolo().equals(ruoloRichiesto)) {
            // Confronto corretto per gli Enum: usare .equals() o !=
            throw new RuntimeException("Accesso negato: ruolo insufficiente");
        }
    }

    // --- REGISTRAZIONE ---

    /**
     * Registra un nuovo utente utilizzando il DTO specifico che include la password.
     */
    public void registra(RegistrazioneDTO registrazioneDTO) { // 🔥 CORREZIONE: Accetta RegistrazioneDTO
        // Controllo se l'email esiste già
        if (utenteRepository.findByEmail(registrazioneDTO.getEmail()).isPresent()) {
            throw new RuntimeException("Email già registrata");
        }

        // Creo il nuovo utente
        Utente nuovoUtente = Utente.builder()
                .email(registrazioneDTO.getEmail())
                // 🔥 La password viene correttamente hashata
                .password(BCrypt.hashpw(registrazioneDTO.getPassword(), BCrypt.gensalt()))
                .nome(registrazioneDTO.getNome())
                .cognome(registrazioneDTO.getCognome())
                .ruolo(Ruolo.valueOf(registrazioneDTO.getRuolo())) // Assumo che 'ruolo' sia una Stringa valida
                .build();

        utenteRepository.save(nuovoUtente);
    }

    // --- LOGIN ---

    /**
     * Effettua il login, verifica la password e restituisce il DTO di risposta con Token e Ruolo.
     */
    public LoginResponseDTO login(LoginDTO loginDTO) { // 🔥 CORREZIONE: Restituisce RegistrazioneDTO

        Utente utente = utenteRepository.findByEmail(loginDTO.getEmail())
                .orElseThrow(() -> new RuntimeException("Credenziali non valide")); // Messaggio generico per sicurezza

        // Verifica la password hashata
        if (!BCrypt.checkpw(loginDTO.getPassword(), utente.getPassword())) {
            throw new RuntimeException("Credenziali non valide"); // Messaggio generico per sicurezza
        }

        // 1. Genera il Token (con la logica Base64 che avevi fornito)
        String token = generateToken(utente);

        // 2. Costruisce il DTO di risposta finale
        LoginResponseDTO responseDTO = new LoginResponseDTO();
        responseDTO.setToken(token);
        responseDTO.setRuolo(utente.getRuolo().name()); // Invia il ruolo come Stringa (es. "ADMIN")

        return responseDTO;
    }
}


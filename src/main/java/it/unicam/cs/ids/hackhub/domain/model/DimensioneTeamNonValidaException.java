package it.unicam.cs.ids.hackhub.domain.model;

/**
 * Eccezione sollevata quando la dimensione del Team supera
 * il limite massimo consentito per l'Hackathon.
 */
public class DimensioneTeamNonValidaException extends RuntimeException {
    public DimensioneTeamNonValidaException(String message) {
        super(message);
    }
}

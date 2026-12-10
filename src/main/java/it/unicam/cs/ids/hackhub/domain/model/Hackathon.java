package it.unicam.cs.ids.hackhub.domain.model;

import it.unicam.cs.ids.hackhub.domain.state.ConclusoState;
import it.unicam.cs.ids.hackhub.domain.state.HackathonState;
import it.unicam.cs.ids.hackhub.domain.state.InCorsoState;
import it.unicam.cs.ids.hackhub.domain.state.InIscrizioneState;
import it.unicam.cs.ids.hackhub.domain.state.InValutazioneState;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.*;

@Entity
public class Hackathon {
    @Id
    private String id;
    private String nome;
    private String regolamento;
    private LocalDateTime scadenzaIscrizioni;
    private LocalDateTime dataInizio;
    private LocalDateTime dataFine;
    private String luogo;
    private double premio;
    private int dimMaxTeam;

    @ManyToOne
    private Organizzatore organizzatore;
    @ManyToOne
    private Giudice giudice;
    @ManyToMany
    private List<Mentore> mentori = new ArrayList<>();

    @ManyToMany
    private List<Team> teamIscritti = new ArrayList<>();
    @OneToMany(cascade = CascadeType.ALL)
    private List<Sottomissione> sottomissioni = new ArrayList<>();
    @OneToMany(cascade = CascadeType.ALL)
    private List<RichiestaSupporto> richiesteSupporto = new ArrayList<>();

    @Transient
    private HackathonState stato;
    private String nomeStato;
    private String idTeamVincitore;

    protected Hackathon() {
    }

    public Hackathon(String id,
                     String nome,
                     String regolamento,
                     LocalDateTime scadenzaIscrizioni,
                     LocalDateTime dataInizio,
                     LocalDateTime dataFine,
                     String luogo,
                     double premio,
                     int dimMaxTeam,
                     Organizzatore organizzatore,
                     Giudice giudice,
                     List<Mentore> mentori,
                     HackathonState statoIniziale) {
        this.id = Objects.requireNonNull(id);
        this.nome = Objects.requireNonNull(nome);
        this.regolamento = Objects.requireNonNull(regolamento);
        this.scadenzaIscrizioni = Objects.requireNonNull(scadenzaIscrizioni);
        this.dataInizio = Objects.requireNonNull(dataInizio);
        this.dataFine = Objects.requireNonNull(dataFine);
        this.luogo = Objects.requireNonNull(luogo);
        this.premio = premio;
        this.dimMaxTeam = dimMaxTeam;
        this.organizzatore = Objects.requireNonNull(organizzatore);
        this.giudice = Objects.requireNonNull(giudice);
        if (mentori == null || mentori.isEmpty()) {
            throw new IllegalArgumentException("È richiesto almeno un mentore.");
        }
        this.mentori.addAll(mentori);
        this.stato = (statoIniziale != null) ? statoIniziale : new InIscrizioneState();
        this.nomeStato = this.stato.getNomeStato();
    }

    @PrePersist
    @PreUpdate
    private void sincronizzaNomeStato() {
        if (this.stato != null) {
            this.nomeStato = this.stato.getNomeStato();
        }
    }

    @PostLoad
    private void ricostruisciStato() {
        this.stato = switch (this.nomeStato != null ? this.nomeStato : "IN_ISCRIZIONE") {
            case "IN_CORSO" -> new InCorsoState();
            case "IN_VALUTAZIONE" -> new InValutazioneState();
            case "CONCLUSO" -> new ConclusoState();
            default -> new InIscrizioneState();
        };
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public String getRegolamento() { return regolamento; }
    public LocalDateTime getScadenzaIscrizioni() { return scadenzaIscrizioni; }
    public LocalDateTime getDataInizio() { return dataInizio; }
    public LocalDateTime getDataFine() { return dataFine; }
    public String getLuogo() { return luogo; }
    public double getPremio() { return premio; }
    public int getDimMaxTeam() { return dimMaxTeam; }
    public Organizzatore getOrganizzatore() { return organizzatore; }
    public Giudice getGiudice() { return giudice; }
    public List<Mentore> getMentori() { return Collections.unmodifiableList(mentori); }
    public List<Team> getTeamIscritti() { return Collections.unmodifiableList(teamIscritti); }
    public List<Sottomissione> getSottomissioni() { return Collections.unmodifiableList(sottomissioni); }
    public List<RichiestaSupporto> getRichiesteSupporto() { return Collections.unmodifiableList(richiesteSupporto); }
    public HackathonState getStato() { return stato; }
    public String getIdTeamVincitore() { return idTeamVincitore; }

    public void setStato(HackathonState stato) {
        this.stato = stato;
    }

    public void avanzaAInCorso() {
        this.stato = new InCorsoState();
    }

    public void avanzaAInValutazione() {
        this.stato = new InValutazioneState();
    }

    public void impostaVincitore(String idTeamVincitore) {
        this.idTeamVincitore = Objects.requireNonNull(idTeamVincitore, "L'id del team vincitore non può essere nullo");
    }

    public void concludi(HackathonState nuovoStato) {
        this.stato = Objects.requireNonNull(nuovoStato);
    }

    public boolean isConcluso() {
        return "CONCLUSO".equals(this.stato.getNomeStato());
    }

    /**
     * Verifica se le iscrizioni sono aperte.
     * È aperto solo se lo stato è IN_ISCRIZIONE e la data/ora attuale non supera scadenzaIscrizioni.
     */
    public boolean isIscrizioneAperta() {
        if (!"IN_ISCRIZIONE".equals(this.stato.getNomeStato())) {
            return false;
        }
        return !LocalDateTime.now().isAfter(scadenzaIscrizioni);
    }

    /**
     * Delega l'iscrizione del team allo stato corrente (State Pattern).
     */
    public void iscriviTeam(Team team) {
        Objects.requireNonNull(team, "Il team non può essere nullo");
        this.stato.iscriviTeam(this, team);
    }

    public boolean isInvioAperto() {
        if (!"IN_CORSO".equals(this.stato.getNomeStato())) {
            return false;
        }
        return !LocalDateTime.now().isAfter(dataFine);
    }

    public boolean isValutazioneAperta(String idGiudice) {
        if (!"IN_VALUTAZIONE".equals(this.stato.getNomeStato())) {
            return false;
        }
        return this.giudice.getId().equals(idGiudice);
    }

    public boolean isSupportoAperto(String idMentore) {
        if (!"IN_CORSO".equals(this.stato.getNomeStato())) {
            return false;
        }
        for (Mentore m : mentori) {
            if (m.getId().equals(idMentore)) {
                return true;
            }
        }
        return false;
    }

    public Sottomissione getSottomissione(String teamId) {
        for (Sottomissione s : sottomissioni) {
            if (s.getTeamId().equals(teamId)) {
                return s;
            }
        }
        return null;
    }

    public Sottomissione trovaSottomissionePerId(String idSottomissione) {
        for (Sottomissione s : sottomissioni) {
            if (s.getId().equals(idSottomissione)) {
                return s;
            }
        }
        return null;
    }

    public RichiestaSupporto trovaRichiestaSupportoPerId(String idRichiesta) {
        for (RichiestaSupporto r : richiesteSupporto) {
            if (r.getId().equals(idRichiesta)) {
                return r;
            }
        }
        return null;
    }

    public boolean tutteSottomissioniValutate() {
        if (sottomissioni.isEmpty()) return false;
        for (Sottomissione s : sottomissioni) {
            if (!s.isValutata()) return false;
        }
        return true;
    }

    public void aggiungiSottomissione(Sottomissione sottomissione) {
        this.sottomissioni.add(Objects.requireNonNull(sottomissione));
    }

    public void aggiungiRichiestaSupporto(RichiestaSupporto richiesta) {
        this.richiesteSupporto.add(Objects.requireNonNull(richiesta));
    }

    public void aggiungiTeamIscritto(Team team) {
        if (!teamIscritti.contains(team)) {
            teamIscritti.add(team);
        }
    }

    public void aggiungiMentore(Mentore mentore) {
        if (!mentori.contains(mentore)) {
            mentori.add(mentore);
        }
    }
}

package model;

import java.time.LocalDateTime;

/**
 * Classe Rdv - Représente un rendez-vous
 */
public class Rdv extends BaseEntity {
    private int patientId;
    private int medecinId;
    private LocalDateTime dateRdv;
    private String statut; // EN_ATTENTE, CONFIRME, ANNULE, TERMINE
    private String motif;
    private String notes;

    public Rdv() {
        super();
        this.statut = "EN_ATTENTE";
    }

    public Rdv(int patientId, int medecinId, LocalDateTime dateRdv, String motif) {
        this();
        this.patientId = patientId;
        this.medecinId = medecinId;
        this.dateRdv = dateRdv;
        this.motif = motif;
    }

    // Getters and Setters
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public int getMedecinId() { return medecinId; }
    public void setMedecinId(int medecinId) { this.medecinId = medecinId; }

    public LocalDateTime getDateRdv() { return dateRdv; }
    public void setDateRdv(LocalDateTime dateRdv) { this.dateRdv = dateRdv; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public String toString() {
        return "Rdv{" +
                "id=" + id +
                ", patientId=" + patientId +
                ", medecinId=" + medecinId +
                ", dateRdv=" + dateRdv +
                ", statut='" + statut + '\'' +
                '}';
    }
}

package model;

import java.time.LocalDateTime;

public class Rdv extends BaseEntity {

    private LocalDateTime dateHeure;
    private String statut;      // PLANIFIE, CONFIRME, ANNULE, TERMINE
    private String motif;
    private Patient patient;
    private Medecin medecin;

    public Rdv() {}

    public Rdv(LocalDateTime dateHeure, Patient patient, Medecin medecin) {
        this.dateHeure = dateHeure;
        this.patient = patient;
        this.medecin = medecin;
        this.statut = "PLANIFIE";
    }

    public LocalDateTime getDateHeure() { return dateHeure; }
    public void setDateHeure(LocalDateTime dateHeure) { this.dateHeure = dateHeure; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public Medecin getMedecin() { return medecin; }
    public void setMedecin(Medecin medecin) { this.medecin = medecin; }

    @Override
    public String toString() {
        return "Rdv{" +
                "id=" + id +
                ", dateHeure=" + dateHeure +
                ", statut='" + statut + '\'' +
                ", patient=" + (patient != null ? patient.getNom() : "null") +
                ", medecin=" + (medecin != null ? medecin.getNom() : "null") +
                '}';
    }
}
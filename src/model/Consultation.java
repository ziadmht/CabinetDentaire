package model;

import java.time.LocalDateTime;

/**
 * Classe Consultation - Représente une consultation médicale
 */
public class Consultation extends BaseEntity {
    private int patientId;
    private int medecinId;
    private LocalDateTime dateConsultation;
    private String diagnostic;
    private String observations;
    private String traitement;
    private double montantConsultation;

    public Consultation() {
        super();
        this.dateConsultation = LocalDateTime.now();
        this.montantConsultation = 0.0;
    }

    public Consultation(int patientId, int medecinId, String diagnostic) {
        this();
        this.patientId = patientId;
        this.medecinId = medecinId;
        this.diagnostic = diagnostic;
    }

    // Getters and Setters
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public int getMedecinId() { return medecinId; }
    public void setMedecinId(int medecinId) { this.medecinId = medecinId; }

    public LocalDateTime getDateConsultation() { return dateConsultation; }
    public void setDateConsultation(LocalDateTime dateConsultation) { this.dateConsultation = dateConsultation; }

    public String getDiagnostic() { return diagnostic; }
    public void setDiagnostic(String diagnostic) { this.diagnostic = diagnostic; }

    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }

    public String getTraitement() { return traitement; }
    public void setTraitement(String traitement) { this.traitement = traitement; }

    public double getMontantConsultation() { return montantConsultation; }
    public void setMontantConsultation(double montantConsultation) { this.montantConsultation = montantConsultation; }

    @Override
    public String toString() {
        return "Consultation{" +
                "id=" + id +
                ", patientId=" + patientId +
                ", medecinId=" + medecinId +
                ", date=" + dateConsultation +
                ", diagnostic='" + diagnostic + '\'' +
                '}';
    }
}

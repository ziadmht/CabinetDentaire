package model;

import java.time.LocalDate;

/**
 * Classe Facture - Représente une facture patient
 */
public class Facture extends BaseEntity {
    private int patientId;
    private LocalDate dateFacture;
    private double montantTotal;
    private double montantPaye;
    private double montantRestant;
    private String statut; // PAYEE, EN_ATTENTE, PARTIELLE
    private String description;
    private LocalDate dateEcheance;

    public Facture() {
        super();
        this.dateFacture = LocalDate.now();
        this.statut = "EN_ATTENTE";
        this.montantPaye = 0.0;
    }

    public Facture(int patientId, double montantTotal) {
        this();
        this.patientId = patientId;
        this.montantTotal = montantTotal;
        this.montantRestant = montantTotal;
    }

    // Getters and Setters
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public LocalDate getDateFacture() { return dateFacture; }
    public void setDateFacture(LocalDate dateFacture) { this.dateFacture = dateFacture; }

    public double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(double montantTotal) { this.montantTotal = montantTotal; }

    public double getMontantPaye() { return montantPaye; }
    public void setMontantPaye(double montantPaye) { 
        this.montantPaye = montantPaye;
        this.montantRestant = this.montantTotal - montantPaye;
        updateStatut();
    }

    public double getMontantRestant() { return montantRestant; }
    public void setMontantRestant(double montantRestant) { this.montantRestant = montantRestant; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDateEcheance() { return dateEcheance; }
    public void setDateEcheance(LocalDate dateEcheance) { this.dateEcheance = dateEcheance; }

    private void updateStatut() {
        if (montantPaye >= montantTotal) {
            this.statut = "PAYEE";
        } else if (montantPaye > 0) {
            this.statut = "PARTIELLE";
        } else {
            this.statut = "EN_ATTENTE";
        }
    }

    @Override
    public String toString() {
        return "Facture{" +
                "id=" + id +
                ", patientId=" + patientId +
                ", montantTotal=" + montantTotal +
                ", statut='" + statut + '\'' +
                ", dateFacture=" + dateFacture +
                '}';
    }
}

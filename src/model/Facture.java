package model;

import java.time.LocalDate;

public class Facture extends BaseEntity {

    private String numero;
    private LocalDate dateFacture;
    private double montantTotal;
    private double montantPaye;
    private String statut;      // PAYEE, IMPAYEE, PARTIELLE
    private Consultation consultation;

    public Facture() {}

    public Facture(String numero, Consultation consultation) {
        this.numero = numero;
        this.dateFacture = LocalDate.now();
        this.consultation = consultation;
        this.montantTotal = 0;
        this.montantPaye = 0;
        this.statut = "IMPAYEE";
    }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public LocalDate getDateFacture() { return dateFacture; }
    public void setDateFacture(LocalDate dateFacture) { this.dateFacture = dateFacture; }

    public double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(double montantTotal) { this.montantTotal = montantTotal; }

    public double getMontantPaye() { return montantPaye; }
    public void setMontantPaye(double montantPaye) {
        this.montantPaye = montantPaye;
        updateStatut();
    }

    public String getStatut() { return statut; }

    public Consultation getConsultation() { return consultation; }
    public void setConsultation(Consultation consultation) { this.consultation = consultation; }

    public double getResteAPayer() {
        return montantTotal - montantPaye;
    }

    private void updateStatut() {
        if (montantPaye >= montantTotal) {
            this.statut = "PAYEE";
        } else if (montantPaye > 0) {
            this.statut = "PARTIELLE";
        } else {
            this.statut = "IMPAYEE";
        }
    }

    @Override
    public String toString() {
        return "Facture{" +
                "id=" + id +
                ", numero='" + numero + '\'' +
                ", montantTotal=" + montantTotal +
                ", resteAPayer=" + getResteAPayer() +
                ", statut='" + statut + '\'' +
                '}';
    }
}

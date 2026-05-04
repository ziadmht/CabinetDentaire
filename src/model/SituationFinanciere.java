package model;

import java.util.ArrayList;
import java.util.List;

public class SituationFinanciere extends BaseEntity {

    private Patient patient;
    private double totalDu;
    private double totalPaye;
    private List<Facture> factures;

    public SituationFinanciere() {
        this.factures = new ArrayList<>();
    }

    public SituationFinanciere(Patient patient) {
        this.patient = patient;
        this.totalDu = 0;
        this.totalPaye = 0;
        this.factures = new ArrayList<>();
    }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public double getTotalDu() { return totalDu; }
    public double getTotalPaye() { return totalPaye; }

    public List<Facture> getFactures() { return factures; }
    public void setFactures(List<Facture> factures) {
        this.factures = (factures != null) ? new ArrayList<>(factures) : new ArrayList<>();
        recalculerTotaux();
    }

    public void addFacture(Facture facture) {
        this.factures.add(facture);
        this.totalDu += facture.getMontantTotal();
        this.totalPaye += facture.getMontantPaye();
    }

    public double getResteAPayer() {
        return totalDu - totalPaye;
    }

   private void recalculerTotaux() {
        this.totalDu = 0;
        this.totalPaye = 0;
        for(Facture f: factures){
            this.totalDu+=f.getMontantTotal();
            this.totalPaye += f.getMontantPaye();
        }
   }

    @Override
    public String toString() {
        return "SituationFinanciere{" +
                "id=" + id +
                ", patient=" + (patient != null ? patient.getNom() : "null") +
                ", totalDu=" + totalDu +
                ", totalPaye=" + totalPaye +
                ", resteAPayer=" + getResteAPayer() +
                '}';
    }
}
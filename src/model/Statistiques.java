package model;

import java.time.YearMonth;

public class Statistiques extends BaseEntity {

    private YearMonth periode;
    private CabinetMedical cabinet;

    // Statistiques patients
    private int nbPatientsTotal;
    private int nbNouveauxPatients;

    // Statistiques rendez-vous
    private int nbRdvsTotal;
    private int nbRdvsRealises;
    private int nbRdvsAnnules;

    // Statistiques financières
    private double chiffreAffaires;
    private double totalCharges;
    private double benefice;

    // Statistiques par médecin (simplifié)
    private String topMedecinNom;
    private int topMedecinNbConsultations;

    public Statistiques() {}

    public Statistiques(YearMonth periode, CabinetMedical cabinet) {
        this.periode = periode;
        this.cabinet = cabinet;
    }

    // Getters/Setters
    public YearMonth getPeriode() { return periode; }
    public void setPeriode(YearMonth periode) { this.periode = periode; }

    public CabinetMedical getCabinet() { return cabinet; }
    public void setCabinet(CabinetMedical cabinet) { this.cabinet = cabinet; }

    public int getNbPatientsTotal() { return nbPatientsTotal; }
    public void setNbPatientsTotal(int nbPatientsTotal) { this.nbPatientsTotal = nbPatientsTotal; }

    public int getNbNouveauxPatients() { return nbNouveauxPatients; }
    public void setNbNouveauxPatients(int nbNouveauxPatients) { this.nbNouveauxPatients = nbNouveauxPatients; }

    public int getNbRdvsTotal() { return nbRdvsTotal; }
    public void setNbRdvsTotal(int nbRdvsTotal) { this.nbRdvsTotal = nbRdvsTotal; }

    public int getNbRdvsRealises() { return nbRdvsRealises; }
    public void setNbRdvsRealises(int nbRdvsRealises) { this.nbRdvsRealises = nbRdvsRealises; }

    public int getNbRdvsAnnules() { return nbRdvsAnnules; }
    public void setNbRdvsAnnules(int nbRdvsAnnules) { this.nbRdvsAnnules = nbRdvsAnnules; }

    public double getChiffreAffaires() { return chiffreAffaires; }
    public void setChiffreAffaires(double chiffreAffaires) { this.chiffreAffaires = chiffreAffaires; }

    public double getTotalCharges() { return totalCharges; }
    public void setTotalCharges(double totalCharges) { this.totalCharges = totalCharges; }

    public double getBenefice() { return benefice; }
    public void setBenefice(double benefice) { this.benefice = benefice; }

    public String getTopMedecinNom() { return topMedecinNom; }
    public void setTopMedecinNom(String topMedecinNom) { this.topMedecinNom = topMedecinNom; }

    public int getTopMedecinNbConsultations() { return topMedecinNbConsultations; }
    public void setTopMedecinNbConsultations(int topMedecinNbConsultations) { this.topMedecinNbConsultations = topMedecinNbConsultations; }

    @Override
    public String toString() {
        return "Statistiques{" +
                "periode=" + periode +
                ", chiffreAffaires=" + chiffreAffaires +
                ", benefice=" + benefice +
                ", nbPatientsTotal=" + nbPatientsTotal +
                '}';
    }
}
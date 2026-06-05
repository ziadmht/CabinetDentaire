package model;

import java.time.LocalDate;

/**
 * Classe Statistiques - Collect les statistiques du cabinet
 */
public class Statistiques extends BaseEntity {
    private LocalDate dateStatistique;
    private int totalPatients;
    private int totalRdv;
    private int totalConsultations;
    private double totalRevenues;
    private double totalDettes;
    private double totalCharges;
    private int rdvValides;
    private int rdvAnnules;

    public Statistiques() {
        super();
        this.dateStatistique = LocalDate.now();
    }

    public LocalDate getDateStatistique() { return dateStatistique; }
    public void setDateStatistique(LocalDate dateStatistique) { this.dateStatistique = dateStatistique; }

    public int getTotalPatients() { return totalPatients; }
    public void setTotalPatients(int totalPatients) { this.totalPatients = totalPatients; }

    public int getTotalRdv() { return totalRdv; }
    public void setTotalRdv(int totalRdv) { this.totalRdv = totalRdv; }

    public int getTotalConsultations() { return totalConsultations; }
    public void setTotalConsultations(int totalConsultations) { this.totalConsultations = totalConsultations; }

    public double getTotalRevenues() { return totalRevenues; }
    public void setTotalRevenues(double totalRevenues) { this.totalRevenues = totalRevenues; }

    public double getTotalDettes() { return totalDettes; }
    public void setTotalDettes(double totalDettes) { this.totalDettes = totalDettes; }

    public double getTotalCharges() { return totalCharges; }
    public void setTotalCharges(double totalCharges) { this.totalCharges = totalCharges; }

    public int getRdvValides() { return rdvValides; }
    public void setRdvValides(int rdvValides) { this.rdvValides = rdvValides; }

    public int getRdvAnnules() { return rdvAnnules; }
    public void setRdvAnnules(int rdvAnnules) { this.rdvAnnules = rdvAnnules; }

    @Override
    public String toString() {
        return "Statistiques{" +
                "date=" + dateStatistique +
                ", totalRevenues=" + totalRevenues +
                '}';
    }
}

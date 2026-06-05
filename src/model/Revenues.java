package model;

import java.time.LocalDate;

/**
 * Classe Revenues - Représente les revenus du cabinet
 */
public class Revenues extends BaseEntity {
    private LocalDate date;
    private double consultations;
    private double actesDentaires;
    private double ventes;
    private double mutuellesRemboursement;
    private double totalRevenues;

    public Revenues() {
        super();
        this.date = LocalDate.now();
    }

    public Revenues(LocalDate date) {
        this();
        this.date = date;
    }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public double getConsultations() { return consultations; }
    public void setConsultations(double consultations) { 
        this.consultations = consultations;
        calculateTotal();
    }

    public double getActesDentaires() { return actesDentaires; }
    public void setActesDentaires(double actesDentaires) { 
        this.actesDentaires = actesDentaires;
        calculateTotal();
    }

    public double getVentes() { return ventes; }
    public void setVentes(double ventes) { 
        this.ventes = ventes;
        calculateTotal();
    }

    public double getMutuellesRemboursement() { return mutuellesRemboursement; }
    public void setMutuellesRemboursement(double mutuellesRemboursement) { 
        this.mutuellesRemboursement = mutuellesRemboursement;
        calculateTotal();
    }

    public double getTotalRevenues() { return totalRevenues; }
    public void setTotalRevenues(double totalRevenues) { this.totalRevenues = totalRevenues; }

    private void calculateTotal() {
        this.totalRevenues = this.consultations + this.actesDentaires + this.ventes + this.mutuellesRemboursement;
    }

    @Override
    public String toString() {
        return "Revenues{" +
                "date=" + date +
                ", totalRevenues=" + totalRevenues +
                '}';
    }
}

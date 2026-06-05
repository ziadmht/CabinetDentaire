package model;

import java.time.LocalDate;

/**
 * Classe Charges - Représente les charges du cabinet
 */
public class Charges extends BaseEntity {
    private LocalDate date;
    private double salaires;
    private double loyer;
    private double fournitures;
    private double equipement;
    private double utilitaires;
    private double autresCharges;
    private double totalCharges;

    public Charges() {
        super();
        this.date = LocalDate.now();
    }

    public Charges(LocalDate date) {
        this();
        this.date = date;
    }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public double getSalaires() { return salaires; }
    public void setSalaires(double salaires) { 
        this.salaires = salaires;
        calculateTotal();
    }

    public double getLoyer() { return loyer; }
    public void setLoyer(double loyer) { 
        this.loyer = loyer;
        calculateTotal();
    }

    public double getFournitures() { return fournitures; }
    public void setFournitures(double fournitures) { 
        this.fournitures = fournitures;
        calculateTotal();
    }

    public double getEquipement() { return equipement; }
    public void setEquipement(double equipement) { 
        this.equipement = equipement;
        calculateTotal();
    }

    public double getUtilitaires() { return utilitaires; }
    public void setUtilitaires(double utilitaires) { 
        this.utilitaires = utilitaires;
        calculateTotal();
    }

    public double getAutresCharges() { return autresCharges; }
    public void setAutresCharges(double autresCharges) { 
        this.autresCharges = autresCharges;
        calculateTotal();
    }

    public double getTotalCharges() { return totalCharges; }
    public void setTotalCharges(double totalCharges) { this.totalCharges = totalCharges; }

    private void calculateTotal() {
        this.totalCharges = this.salaires + this.loyer + this.fournitures + 
                           this.equipement + this.utilitaires + this.autresCharges;
    }

    @Override
    public String toString() {
        return "Charges{" +
                "date=" + date +
                ", totalCharges=" + totalCharges +
                '}';
    }
}

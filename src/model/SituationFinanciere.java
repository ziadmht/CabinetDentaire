package model;

/**
 * Classe SituationFinanciere - Etat financier du cabinet
 */
public class SituationFinanciere extends BaseEntity {
    private double totalRevenues;
    private double totalCharges;
    private double benefice;
    private double dettesClients;
    private int nombreFacturesPayees;
    private int nombreFacturesEnAttente;
    private double tauxRendement;

    public SituationFinanciere() {
        super();
    }

    public double getTotalRevenues() { return totalRevenues; }
    public void setTotalRevenues(double totalRevenues) { 
        this.totalRevenues = totalRevenues;
        calculateBenefit();
    }

    public double getTotalCharges() { return totalCharges; }
    public void setTotalCharges(double totalCharges) { 
        this.totalCharges = totalCharges;
        calculateBenefit();
    }

    public double getBenefit() { return benefice; }
    public void setBenefit(double benefice) { this.benefice = benefice; }

    public double getDettesClients() { return dettesClients; }
    public void setDettesClients(double dettesClients) { this.dettesClients = dettesClients; }

    public int getNombreFacturesPayees() { return nombreFacturesPayees; }
    public void setNombreFacturesPayees(int nombreFacturesPayees) { this.nombreFacturesPayees = nombreFacturesPayees; }

    public int getNombreFacturesEnAttente() { return nombreFacturesEnAttente; }
    public void setNombreFacturesEnAttente(int nombreFacturesEnAttente) { this.nombreFacturesEnAttente = nombreFacturesEnAttente; }

    public double getTauxRendement() { return tauxRendement; }
    public void setTauxRendement(double tauxRendement) { this.tauxRendement = tauxRendement; }

    private void calculateBenefit() {
        this.benefice = this.totalRevenues - this.totalCharges;
    }

    @Override
    public String toString() {
        return "SituationFinanciere{" +
                "totalRevenues=" + totalRevenues +
                ", totalCharges=" + totalCharges +
                ", benefice=" + benefice +
                '}';
    }
}

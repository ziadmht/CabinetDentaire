package model;

public class Secretaire extends Staff {

    private String numCNSS;
    private double commission;

    public Secretaire() {}

    public Secretaire(String nom, String email, String password, String matricule, String telephone, String numCNSS, double commission) {
        super(nom, email, password, matricule, telephone);
        this.numCNSS = numCNSS;
        this.commission = commission;
    }

    public String getNumCNSS() { return numCNSS; }
    public void setNumCNSS(String numCNSS) { this.numCNSS = numCNSS; }

    public double getCommission() { return commission; }
    public void setCommission(double commission) { this.commission = commission; }

    @Override
    public String toString() {
        return "Secretaire{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                ", numCNSS='" + numCNSS + '\'' +
                ", commission=" + commission +
                '}';
    }
}
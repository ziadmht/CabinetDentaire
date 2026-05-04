package model;

public class Medicament extends BaseEntity {

    private String nom;
    private String dosage;      // ex: "500mg"
    private String type;        // ANTIBIOTIQUE, ANALGESIQUE, etc.
    private String forme;       // COMPRIME, SIROP, INJECTION
    private double prixUnitaire;

    public Medicament() {}

    public Medicament(String nom, String dosage, String type, double prixUnitaire) {
        this.nom = nom;
        this.dosage = dosage;
        this.type = type;
        this.prixUnitaire = prixUnitaire;
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getForme() { return forme; }
    public void setForme(String forme) { this.forme = forme; }

    public double getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(double prixUnitaire) { this.prixUnitaire = prixUnitaire; }

    @Override
    public String toString() {
        return "Medicament{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", dosage='" + dosage + '\'' +
                ", prixUnitaire=" + prixUnitaire +
                '}';
    }
}

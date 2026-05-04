package model;

import java.time.LocalDate;

public class Charges extends BaseEntity {

    private String libelle;
    private double montant;
    private LocalDate dateCharge;
    private String categorie;   // LOYER, SALAIRE, FOURNITURE, etc.
    private String description;

    public Charges() {}

    public Charges(String libelle, double montant, LocalDate dateCharge, String categorie) {
        this.libelle = libelle;
        this.montant = montant;
        this.dateCharge = dateCharge;
        this.categorie = categorie;
    }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public LocalDate getDateCharge() { return dateCharge; }
    public void setDateCharge(LocalDate dateCharge) { this.dateCharge = dateCharge; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "Charges{" +
                "id=" + id +
                ", libelle='" + libelle + '\'' +
                ", montant=" + montant +
                ", categorie='" + categorie + '\'' +
                '}';
    }
}

package model;

/**
 * Classe Medicament - Représente un médicament disponible
 */
public class Medicament extends BaseEntity {
    private String nom;
    private String description;
    private String composition;
    private String dosageStandard;
    private double prix;
    private int quantiteStock;
    private String dateExpiration;

    public Medicament() {
        super();
    }

    public Medicament(String nom, String dosageStandard, double prix) {
        this();
        this.nom = nom;
        this.dosageStandard = dosageStandard;
        this.prix = prix;
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getComposition() { return composition; }
    public void setComposition(String composition) { this.composition = composition; }

    public String getDosageStandard() { return dosageStandard; }
    public void setDosageStandard(String dosageStandard) { this.dosageStandard = dosageStandard; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public int getQuantiteStock() { return quantiteStock; }
    public void setQuantiteStock(int quantiteStock) { this.quantiteStock = quantiteStock; }

    public String getDateExpiration() { return dateExpiration; }
    public void setDateExpiration(String dateExpiration) { this.dateExpiration = dateExpiration; }

    @Override
    public String toString() {
        return "Medicament{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prix=" + prix +
                '}';
    }
}

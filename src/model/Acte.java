package model;

public class Acte extends BaseEntity {

    private String nom;
    private String description;
    private double tarif;
    private String codeCCAM;    // Code médical français
    private int dureeEstimee;   // en minutes

    public Acte() {}

    public Acte(String nom, double tarif, String codeCCAM) {
        this.nom = nom;
        this.tarif = tarif;
        this.codeCCAM = codeCCAM;
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getTarif() { return tarif; }
    public void setTarif(double tarif) { this.tarif = tarif; }

    public String getCodeCCAM() { return codeCCAM; }
    public void setCodeCCAM(String codeCCAM) { this.codeCCAM = codeCCAM; }

    public int getDureeEstimee() { return dureeEstimee; }
    public void setDureeEstimee(int dureeEstimee) { this.dureeEstimee = dureeEstimee; }

    @Override
    public String toString() {
        return "Acte{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", tarif=" + tarif +
                ", codeCCAM='" + codeCCAM + '\'' +
                '}';
    }
}
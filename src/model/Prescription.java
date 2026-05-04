package model;

public class Prescription extends BaseEntity {

    private int quantite;
    private String frequence;   // ex: "2 fois par jour"
    private String duree;       // ex: "7 jours"
    private Ordonnance ordonnance;
    private Medicament medicament;

    public Prescription() {
    }

    public Prescription(int quantite, String frequence, String duree, Ordonnance ordonnance, Medicament medicament) {
        this.quantite = quantite;
        this.frequence = frequence;
        this.duree = duree;
        this.ordonnance = ordonnance;
        this.medicament = medicament;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public String getFrequence() {
        return frequence;
    }

    public void setFrequence(String frequence) {
        this.frequence = frequence;
    }

    public String getDuree() {
        return duree;
    }

    public void setDuree(String duree) {
        this.duree = duree;
    }

    public Ordonnance getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(Ordonnance ordonnance) {
        this.ordonnance = ordonnance;
    }

    public Medicament getMedicament() {
        return medicament;
    }

    public void setMedicament(Medicament medicament) {
        this.medicament = medicament;
    }

    @Override
    public String toString() {
        return "Prescription{" +
                "id=" + id +
                ", quantite=" + quantite +
                ", frequence='" + frequence + '\'' +
                ", duree='" + duree + '\'' +
                ", medicament=" + (medicament != null ? medicament.getNom() : "null") +
                '}';
    }
}
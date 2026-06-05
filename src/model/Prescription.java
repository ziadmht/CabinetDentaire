package model;

/**
 * Classe Prescription - Représente une prescription de médicament
 */
public class Prescription extends BaseEntity {
    private int ordonnanceId;
    private int medicamentId;
    private String dosage;
    private String frequence;
    private int dureeJours;
    private String instructions;

    public Prescription() {
        super();
    }

    public Prescription(int ordonnanceId, int medicamentId, String dosage) {
        this();
        this.ordonnanceId = ordonnanceId;
        this.medicamentId = medicamentId;
        this.dosage = dosage;
    }

    public int getOrdonnanceId() { return ordonnanceId; }
    public void setOrdonnanceId(int ordonnanceId) { this.ordonnanceId = ordonnanceId; }

    public int getMedicamentId() { return medicamentId; }
    public void setMedicamentId(int medicamentId) { this.medicamentId = medicamentId; }

    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }

    public String getFrequence() { return frequence; }
    public void setFrequence(String frequence) { this.frequence = frequence; }

    public int getDureeJours() { return dureeJours; }
    public void setDureeJours(int dureeJours) { this.dureeJours = dureeJours; }

    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }

    @Override
    public String toString() {
        return "Prescription{" +
                "id=" + id +
                ", medicamentId=" + medicamentId +
                ", dosage='" + dosage + '\'' +
                '}';
    }
}

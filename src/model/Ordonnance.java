package model;

/**
 * Classe Ordonnance - Représente une ordonnance médicale
 */
public class Ordonnance extends BaseEntity {
    private int consultationId;
    private int medecinId;
    private int patientId;
    private String medicamentsPrescrits;
    private String posologie;
    private String duree;
    private String notes;

    public Ordonnance() {
        super();
    }

    public Ordonnance(int consultationId, int medecinId, int patientId) {
        this();
        this.consultationId = consultationId;
        this.medecinId = medecinId;
        this.patientId = patientId;
    }

    // Getters and Setters
    public int getConsultationId() { return consultationId; }
    public void setConsultationId(int consultationId) { this.consultationId = consultationId; }

    public int getMedecinId() { return medecinId; }
    public void setMedecinId(int medecinId) { this.medecinId = medecinId; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getMedicamentsPrescrits() { return medicamentsPrescrits; }
    public void setMedicamentsPrescrits(String medicamentsPrescrits) { this.medicamentsPrescrits = medicamentsPrescrits; }

    public String getPosologie() { return posologie; }
    public void setPosologie(String posologie) { this.posologie = posologie; }

    public String getDuree() { return duree; }
    public void setDuree(String duree) { this.duree = duree; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public String toString() {
        return "Ordonnance{" +
                "id=" + id +
                ", consultationId=" + consultationId +
                ", medicaments='" + medicamentsPrescrits + '\'' +
                '}';
    }
}

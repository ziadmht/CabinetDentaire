package model;

import java.time.LocalDate;

/**
 * Classe Antecedent - Représente un antécédent médical du patient
 */
public class Antecedent extends BaseEntity {
    private int patientId;
    private String type; // MALADIE, ALLERGIE, INTERVETNION, etc.
    private String description;
    private LocalDate dateAntecedent;
    private String traitement;
    private String statut; // GUERI, ACTIF, EN_COURS

    public Antecedent() {
        super();
    }

    public Antecedent(int patientId, String type, String description) {
        this();
        this.patientId = patientId;
        this.type = type;
        this.description = description;
        this.dateAntecedent = LocalDate.now();
    }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDateAntecedent() { return dateAntecedent; }
    public void setDateAntecedent(LocalDate dateAntecedent) { this.dateAntecedent = dateAntecedent; }

    public String getTraitement() { return traitement; }
    public void setTraitement(String traitement) { this.traitement = traitement; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    @Override
    public String toString() {
        return "Antecedent{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}

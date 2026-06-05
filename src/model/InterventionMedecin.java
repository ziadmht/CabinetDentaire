package model;

import java.time.LocalDateTime;

/**
 * Classe InterventionMedecin - Représente une intervention médicale effectuée
 */
public class InterventionMedecin extends BaseEntity {
    private int medecinId;
    private int patientId;
    private int acteId;
    private LocalDateTime dateIntervention;
    private String duree;
    private String description;
    private boolean complication;
    private String descriptionComplication;

    public InterventionMedecin() {
        super();
        this.dateIntervention = LocalDateTime.now();
        this.complication = false;
    }

    public InterventionMedecin(int medecinId, int patientId, int acteId) {
        this();
        this.medecinId = medecinId;
        this.patientId = patientId;
        this.acteId = acteId;
    }

    public int getMedecinId() { return medecinId; }
    public void setMedecinId(int medecinId) { this.medecinId = medecinId; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public int getActeId() { return acteId; }
    public void setActeId(int acteId) { this.acteId = acteId; }

    public LocalDateTime getDateIntervention() { return dateIntervention; }
    public void setDateIntervention(LocalDateTime dateIntervention) { this.dateIntervention = dateIntervention; }

    public String getDuree() { return duree; }
    public void setDuree(String duree) { this.duree = duree; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isComplication() { return complication; }
    public void setComplication(boolean complication) { this.complication = complication; }

    public String getDescriptionComplication() { return descriptionComplication; }
    public void setDescriptionComplication(String descriptionComplication) { this.descriptionComplication = descriptionComplication; }

    @Override
    public String toString() {
        return "InterventionMedecin{" +
                "id=" + id +
                ", medecinId=" + medecinId +
                ", patientId=" + patientId +
                '}';
    }
}

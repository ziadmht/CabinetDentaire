package model;

import java.time.LocalDateTime;

/**
 * Classe DossierMedical - Dossier médical d'un patient
 */
public class DossierMedical extends BaseEntity {
    private int patientId;
    private String groupeSanguin;
    private String allergies;
    private String maladiesChroniques;
    private String medicamentsActuels;
    private LocalDateTime dateCreationDossier;
    private LocalDateTime dateNettoyageLast;
    private double poidsDernier;
    private double tailleDernier;

    public DossierMedical() {
        super();
        this.dateCreationDossier = LocalDateTime.now();
    }

    public DossierMedical(int patientId) {
        this();
        this.patientId = patientId;
    }

    // Getters and Setters
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getGroupeSanguin() { return groupeSanguin; }
    public void setGroupeSanguin(String groupeSanguin) { this.groupeSanguin = groupeSanguin; }

    public String getAllergies() { return allergies; }
    public void setAllergies(String allergies) { this.allergies = allergies; }

    public String getMaladiesChroniques() { return maladiesChroniques; }
    public void setMaladiesChroniques(String maladiesChroniques) { this.maladiesChroniques = maladiesChroniques; }

    public String getMedicamentsActuels() { return medicamentsActuels; }
    public void setMedicamentsActuels(String medicamentsActuels) { this.medicamentsActuels = medicamentsActuels; }

    public LocalDateTime getDateCreationDossier() { return dateCreationDossier; }
    public void setDateCreationDossier(LocalDateTime dateCreationDossier) { this.dateCreationDossier = dateCreationDossier; }

    public LocalDateTime getDateNettoyageLast() { return dateNettoyageLast; }
    public void setDateNettoyageLast(LocalDateTime dateNettoyageLast) { this.dateNettoyageLast = dateNettoyageLast; }

    public double getPoidsDernier() { return poidsDernier; }
    public void setPoidsDernier(double poidsDernier) { this.poidsDernier = poidsDernier; }

    public double getTailleDernier() { return tailleDernier; }
    public void setTailleDernier(double tailleDernier) { this.tailleDernier = tailleDernier; }

    @Override
    public String toString() {
        return "DossierMedical{" +
                "id=" + id +
                ", patientId=" + patientId +
                ", groupeSanguin='" + groupeSanguin + '\'' +
                '}';
    }
}

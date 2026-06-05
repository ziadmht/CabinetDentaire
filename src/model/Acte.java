package model;

import java.time.LocalDate;

/**
 * Classe Acte - Représente un acte dentaire effectué
 */
public class Acte extends BaseEntity {
    private int consultationId;
    private String codeActe;
    private String description;
    private String typeActe; // DETARTRAGE, PLOMBAGE, EXTRACTION, etc.
    private double tarif;
    private LocalDate dateActe;
    private String statut;

    public Acte() {
        super();
    }

    public Acte(int consultationId, String codeActe, String description) {
        this();
        this.consultationId = consultationId;
        this.codeActe = codeActe;
        this.description = description;
        this.dateActe = LocalDate.now();
    }

    public int getConsultationId() { return consultationId; }
    public void setConsultationId(int consultationId) { this.consultationId = consultationId; }

    public String getCodeActe() { return codeActe; }
    public void setCodeActe(String codeActe) { this.codeActe = codeActe; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTypeActe() { return typeActe; }
    public void setTypeActe(String typeActe) { this.typeActe = typeActe; }

    public double getTarif() { return tarif; }
    public void setTarif(double tarif) { this.tarif = tarif; }

    public LocalDate getDateActe() { return dateActe; }
    public void setDateActe(LocalDate dateActe) { this.dateActe = dateActe; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    @Override
    public String toString() {
        return "Acte{" +
                "id=" + id +
                ", codeActe='" + codeActe + '\'' +
                ", tarif=" + tarif +
                '}';
    }
}

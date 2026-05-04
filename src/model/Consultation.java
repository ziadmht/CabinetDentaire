package model;
import java.time.LocalDateTime;
public class Consultation extends BaseEntity{
    private LocalDateTime dateConsultation;
    private String statut;// PLANIFIEE, TERMINEE, ANNULEE\
    private String diagnostic;
    private String observations;
    private DossierMedical dossierMedical;
    //constructeur et constructeur parametrer
    public Consultation() {}
    public Consultation(LocalDateTime dateConsultation, String status, DossierMedical dossierMedical) {
        this.dateConsultation = dateConsultation;
        this.statut= statut;
        this.dossierMedical = dossierMedical;
    }

    public LocalDateTime getDateConsultation() { return dateConsultation; }
    public void setDateConsultation(LocalDateTime dateConsultation) { this.dateConsultation = dateConsultation; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getDiagnostic() { return diagnostic; }
    public void setDiagnostic(String diagnostic) { this.diagnostic = diagnostic; }

    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }

    public DossierMedical getDossierMedical() { return dossierMedical; }
    public void setDossierMedical(DossierMedical dossierMedical) { this.dossierMedical = dossierMedical; }

    @Override
    public String toString() {
        return "Consultation{" +
                "id=" + id +
                ", dateConsultation=" + dateConsultation +
                ", statut='" + statut + '\'' +
                ", diagnostic='" + diagnostic + '\'' +
                '}';
    }
}

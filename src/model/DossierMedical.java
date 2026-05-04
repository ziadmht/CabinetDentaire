package model;
import java.util.ArrayList;
import java.util.List;
public class DossierMedical extends BaseEntity{

    private Patient patient;  // lien 1-1 avec Patient
   // private List<Consultation> consultations;
   // private List<Ordonnance> ordonnances;
   // private List<Certificat> certificats;
    //private List<Antecedent> antecedents;

    public DossierMedical() {
      //  this.consultations = new ArrayList<>();
      //  this.ordonnances = new ArrayList<>();
       // this.certificats = new ArrayList<>();
       // this.antecedents = new ArrayList<>();
    }

    public DossierMedical(Patient patient) {
        this.patient = patient;
       // this.consultations = new ArrayList<>();
       // this.ordonnances = new ArrayList<>();
       // this.certificats = new ArrayList<>();
       //j2  this.antecedents = new ArrayList<>();
    }

    // Getters/Setters
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public List<Consultation> getConsultations() { return consultations; }
    public void setConsultations(List<Consultation> consultations) {
        this.consultations = (consultations != null) ? new ArrayList<>(consultations) : new ArrayList<>();
    }

    public List<Ordonnance> getOrdonnances() { return ordonnances; }
    public void setOrdonnances(List<Ordonnance> ordonnances) {
        this.ordonnances = (ordonnances != null) ? new ArrayList<>(ordonnances) : new ArrayList<>();
    }

    public List<Certificat> getCertificats() { return certificats; }
    public void setCertificats(List<Certificat> certificats) {
        this.certificats = (certificats != null) ? new ArrayList<>(certificats) : new ArrayList<>();
    }

    public List<Antecedent> getAntecedents() { return antecedents; }
    public void setAntecedents(List<Antecedent> antecedents) {
        this.antecedents = (antecedents != null) ? new ArrayList<>(antecedents) : new ArrayList<>();
    }

    // Méthodes utilitaires
    public void addConsultation(Consultation consultation) {
        this.consultations.add(consultation);
    }

    public void addOrdonnance(Ordonnance ordonnance) {
        this.ordonnances.add(ordonnance);
    }

    public void addCertificat(Certificat certificat) {
        this.certificats.add(certificat);
    }

    public void addAntecedent(Antecedent antecedent) {
        this.antecedents.add(antecedent);
    }

    @Override
    public String toString() {
        return "DossierMedical{" +
                "id=" + id +
                ", patient=" + (patient != null ? patient.getNom() + " " + patient.getPrenom() : "null") +
                ", nbConsultations=" + consultations.size() +
                ", nbOrdonnances=" + ordonnances.size() +
                '}';
    }
}

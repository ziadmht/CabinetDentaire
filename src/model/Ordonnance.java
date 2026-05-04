package model;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
public class Ordonnance extends BaseEntity{
    private LocalDate dateOrdonnance;
    private String instructions;
    private DossierMedical dossierMedical;
    private List<Prescription> prescriptions;
    public Ordonnance(){
        this.prescriptions=new ArrayList<>();
    }
    public Ordonnance(LocalDate dateOrdonnance, DossierMedical dossierMedical) {
        this.dateOrdonnance = dateOrdonnance;
        this.dossierMedical = dossierMedical;
        this.prescriptions = new ArrayList<>();
    }
    public LocalDate getDateOrdonnance() { return dateOrdonnance; }
    public void setDateOrdonnance(LocalDate dateOrdonnance) { this.dateOrdonnance = dateOrdonnance; }

    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }

    public DossierMedical getDossierMedical() { return dossierMedical; }
    public void setDossierMedical(DossierMedical dossierMedical) { this.dossierMedical = dossierMedical; }

    public List<Prescription> getPrescriptions() { return prescriptions; }
    public void setPrescriptions(List<Prescription> prescriptions) {
        this.prescriptions = (prescriptions != null) ? new ArrayList<>(prescriptions) : new ArrayList<>();
    }

    public void addPrescription(Prescription prescription) {
        this.prescriptions.add(prescription);
    }

    @Override
    public String toString() {
        return "Ordonnance{" +
                "id=" + id +
                ", dateOrdonnance=" + dateOrdonnance +
                ", nbPrescriptions=" + prescriptions.size() +
                '}';
    }
}

package model;
import java.time.LocalDate;
public class Antecedent extends BaseEntity {

    private String nom;
    private String categorie;      // ALLERGIE, MALADIE, CHIRURGIE, etc.
    private String niveauRisque;   // FAIBLE, MOYEN, ELEVE
    private LocalDate dateDiagnostic;
    private String description;
    private Patient patient;

    public Antecedent() {}

    public Antecedent(String nom, String categorie, Patient patient) {
        this.nom = nom;
        this.categorie = categorie;
        this.patient = patient;
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public String getNiveauRisque() { return niveauRisque; }
    public void setNiveauRisque(String niveauRisque) { this.niveauRisque = niveauRisque; }

    public LocalDate getDateDiagnostic() { return dateDiagnostic; }
    public void setDateDiagnostic(LocalDate dateDiagnostic) { this.dateDiagnostic = dateDiagnostic; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    @Override
    public String toString() {
        return "Antecedent{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", categorie='" + categorie + '\'' +
                ", niveauRisque='" + niveauRisque + '\'' +
                '}';
    }
}

package model;

/**
 * Classe Medecin - Hérite d'Utilisateur avec données spécifiques au médecin
 */
public class Medecin extends Utilisateur {
    private String specialite;
    private String numeroLicence;
    private String telephone;
    private double tarifConsultation;

    public Medecin() {
        super();
    }

    public Medecin(String nom, String email, String password, String specialite) {
        super(nom, email, password);
        this.specialite = specialite;
    }

    // Getters and Setters
    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    public String getNumeroLicence() { return numeroLicence; }
    public void setNumeroLicence(String numeroLicence) { this.numeroLicence = numeroLicence; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public double getTarifConsultation() { return tarifConsultation; }
    public void setTarifConsultation(double tarifConsultation) { this.tarifConsultation = tarifConsultation; }

    @Override
    public String toString() {
        return "Medecin{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                ", specialite='" + specialite + '\'' +
                '}';
    }
}

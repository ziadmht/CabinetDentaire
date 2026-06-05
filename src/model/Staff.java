package model;

/**
 * Classe Staff - Classe de base pour le personnel du cabinet
 */
public class Staff extends Utilisateur {
    private String numeroEmploye;
    private String dateEmbauche;
    private String departement;
    private double salaire;
    private String qualification;

    public Staff() {
        super();
    }

    public Staff(String nom, String email, String password) {
        super(nom, email, password);
    }

    public String getNumeroEmploye() { return numeroEmploye; }
    public void setNumeroEmploye(String numeroEmploye) { this.numeroEmploye = numeroEmploye; }

    public String getDateEmbauche() { return dateEmbauche; }
    public void setDateEmbauche(String dateEmbauche) { this.dateEmbauche = dateEmbauche; }

    public String getDepartement() { return departement; }
    public void setDepartement(String departement) { this.departement = departement; }

    public double getSalaire() { return salaire; }
    public void setSalaire(double salaire) { this.salaire = salaire; }

    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }

    @Override
    public String toString() {
        return "Staff{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", departement='" + departement + '\'' +
                '}';
    }
}

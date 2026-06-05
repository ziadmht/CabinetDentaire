package model;

/**
 * Classe Secretaire - Hérite d'Utilisateur avec données spécifiques à la secrétaire
 */
public class Secretaire extends Utilisateur {
    private String departement;
    private String telephone;
    private String horairesWork;

    public Secretaire() {
        super();
    }

    public Secretaire(String nom, String email, String password, String departement) {
        super(nom, email, password);
        this.departement = departement;
    }

    // Getters and Setters
    public String getDepartement() { return departement; }
    public void setDepartement(String departement) { this.departement = departement; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getHorairesWork() { return horairesWork; }
    public void setHorairesWork(String horairesWork) { this.horairesWork = horairesWork; }

    @Override
    public String toString() {
        return "Secretaire{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                ", departement='" + departement + '\'' +
                '}';
    }
}

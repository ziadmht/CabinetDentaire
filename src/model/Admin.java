package model;

/**
 * Classe Admin - Hérite d'Utilisateur avec privilèges d'administration
 */
public class Admin extends Utilisateur {
    private String departement;
    private String telephone;

    public Admin() {
        super();
    }

    public Admin(String nom, String email, String password, String role, String departement) {
        super(nom, email, password);
        this.departement = departement;
    }

    // Getters and Setters
    public String getDepartement() { return departement; }
    public void setDepartement(String departement) { this.departement = departement; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    @Override
    public String toString() {
        return "Admin{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                ", departement='" + departement + '\'' +
                '}';
    }
}

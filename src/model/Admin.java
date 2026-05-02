package model;

public class Admin extends Utilisateur{
    // Attributs spécifiques à l'administrateur
    private String niveauAcces;   // "SUPER_ADMIN", "ADMIN_STANDARD"
    private String departement; // "IT", "GESTION", "RH"
    // Constructeur par défaut
    public Admin() {
        super();
    }

    // Constructeur avec paramètres
    public Admin(String nom, String email, String password, String niveauAcces) {
        super(nom, email, password);
        this.niveauAcces = niveauAcces;
    }
    // Constructeur complet
    public Admin(String nom, String email, String password, String niveauAcces, String departement) {
        super(nom, email, password);
        this.niveauAcces = niveauAcces;
        this.departement = departement;
    }
    // Getters et Setters
    public String getNiveauAcces() {
        return niveauAcces;
    }

    public void setNiveauAcces(String niveauAcces) {
        this.niveauAcces = niveauAcces;
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }
    @Override
    public String toString() {
        return "Admin{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                ", niveauAcces='" + niveauAcces + '\'' +
                ", departement='" + departement + '\'' +
                ", roles=" + (roles != null ? roles.stream().map(Role::getLibelle).toList() : "[]") +
                ", dateCreation=" + dateCreation +
                ", creePar='" + creePar + '\'' +
                '}';
    }
}

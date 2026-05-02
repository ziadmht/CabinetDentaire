package model;

public abstract class Staff extends Utilisateur {

    // Attributs spécifiques au personnel
    protected String matricule;   // Numéro d'employé
    protected String telephone;   // Téléphone professionnel
    protected String adresse;     // Adresse professionnelle

    // Constructeur par défaut
    public Staff() {
        super();
    }

    // Constructeur avec paramètres
    public Staff(String nom, String email, String password, String matricule, String telephone) {
        super(nom, email, password);
        this.matricule = matricule;
        this.telephone = telephone;
    }

    // Getters et Setters
    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    @Override
    public String toString() {
        return "Staff{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                ", matricule='" + matricule + '\'' +
                ", telephone='" + telephone + '\'' +
                ", roles=" + (roles != null ? roles.stream().map(Role::getLibelle).toList() : "[]") +
                ", dateCreation=" + dateCreation +
                ", creePar='" + creePar + '\'' +
                '}';
    }
}
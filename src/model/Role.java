package model;
import java.util.ArrayList;
import java.util.List;
public class Role extends BaseEntity{
    //Attributs

    private String libelle;           // "ADMIN", "MEDECIN", "SECRETAIRE"
    private List<String> privileges;  // Liste des permissions

    // Constructeur par défaut
    public Role() {
        this.privileges = new ArrayList<>();
    }

    // Constructeur avec paramètres
    public Role(String libelle, List<String> privileges) {
        this.libelle = libelle;
        this.privileges = (privileges != null) ? new ArrayList<>(privileges) : new ArrayList<>();
    }
    // Getters et Setters
    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public List<String> getPrivileges() {
        return privileges;
    }

    public void setPrivileges(List<String> privileges) {
        this.privileges = privileges;
    }

    // Ajouter un privilège
    public void addPrivilege(String privilege) {
        if (this.privileges == null) {
            this.privileges = new ArrayList<>();
        }
        this.privileges.add(privilege);
    }

    // Vérifier si le rôle a un privilège spécifique
    public boolean hasPrivilege(String privilege) {
        return privileges != null && privileges.contains(privilege);
    }
    @Override
    public String toString() {
        return "Role{" +
                "id=" + id +
                ", libelle='" + libelle + '\'' +
                ", privileges=" + privileges +
                ", dateCreation=" + dateCreation +
                ", creePar='" + creePar + '\'' +
                '}';
    }
}

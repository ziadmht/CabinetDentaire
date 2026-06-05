package model;

import java.util.List;

/**
 * Classe Role - Représente un rôle avec ses privilèges
 */
public class Role extends BaseEntity {
    private String nom;
    private String description;
    private List<String> privileges;

    public Role() {
        super();
    }

    public Role(String nom, List<String> privileges) {
        this();
        this.nom = nom;
        this.privileges = privileges;
    }

    // Getters and Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getPrivileges() { return privileges; }
    public void setPrivileges(List<String> privileges) { this.privileges = privileges; }

    public void addPrivilege(String privilege) {
        if (!this.privileges.contains(privilege)) {
            this.privileges.add(privilege);
        }
    }

    @Override
    public String toString() {
        return "Role{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", privileges=" + privileges +
                '}';
    }
}

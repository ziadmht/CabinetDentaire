package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Utilisateur - Classe de base pour tous les utilisateurs du système
 */
public class Utilisateur extends BaseEntity {
    protected String nom;
    protected String email;
    protected String password;
    protected List<Role> roles;
    protected boolean actif;

    public Utilisateur() {
        super();
        this.roles = new ArrayList<>();
        this.actif = true;
    }

    public Utilisateur(String nom, String email, String password) {
        this();
        this.nom = nom;
        this.email = email;
        this.password = password;
    }

    // Getters and Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public List<Role> getRoles() { return roles; }
    public void setRoles(List<Role> roles) { this.roles = roles; }

    public void addRole(Role role) {
        if (!this.roles.contains(role)) {
            this.roles.add(role);
        }
    }

    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }

    public boolean hasRole(String roleName) {
        return roles.stream().anyMatch(r -> r.getNom().equals(roleName));
    }

    public boolean hasPrivilege(String privilege) {
        return roles.stream()
                .anyMatch(r -> r.getPrivileges().contains(privilege));
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                ", roles=" + roles +
                '}';
    }
}

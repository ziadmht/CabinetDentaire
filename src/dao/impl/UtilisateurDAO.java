package dao.impl;

import model.Utilisateur;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DAO pour gérer les Utilisateurs
 * Hérite d'AbstractDAO et ajoute findByEmail pour l'authentification
 */
public class UtilisateurDAO extends AbstractDAO<Utilisateur> {
    
    /**
     * Recherche un utilisateur par son email
     * Utilisé pour la connexion (login)
     */
    public Utilisateur findByEmail(String email) {
        return getStorage().values().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Recherche tous les utilisateurs d'un certain rôle
     */
    public List<Utilisateur> findByRole(String roleName) {
        return getStorage().values().stream()
                .filter(u -> u.hasRole(roleName))
                .collect(Collectors.toList());
    }
    
    /**
     * Recherche tous les médecins
     */
    public List<Utilisateur> findAllMedecins() {
        return findByRole("MEDECIN");
    }
    
    /**
     * Recherche tous les secrétaires
     */
    public List<Utilisateur> findAllSecretaires() {
        return findByRole("SECRETAIRE");
    }
    
    /**
     * Vérifie si un utilisateur existe par email
     */
    public boolean existsByEmail(String email) {
        return findByEmail(email) != null;
    }
}

package dao.impl;

import model.Utilisateur;
import java.util.Optional;

public class UtilisateurDAO extends AbstractDAO<Utilisateur> {

    public Optional<Utilisateur> findByEmail(String email) {
        return storage.values().stream()
                .filter(u -> email.equals(u.getEmail()))
                .findFirst();
    }
}

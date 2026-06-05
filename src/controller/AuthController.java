package controller;

import model.Utilisateur;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AuthController {

    private List<Utilisateur> utilisateurs;

    public AuthController(List<Utilisateur> utilisateurs) {
        this.utilisateurs = new ArrayList<>(utilisateurs);
    }

    public Utilisateur login(String email, String password) {
        if (email == null || password == null) return null;
        return utilisateurs.stream()
                .filter(u -> email.equals(u.getEmail()) && password.equals(u.getPassword()))
                .findFirst()
                .orElse(null);
    }

    public List<Utilisateur> getTousLesUtilisateurs() {
        return new ArrayList<>(utilisateurs);
    }

    public Optional<Utilisateur> chercherParId(int id) {
        return utilisateurs.stream().filter(u -> u.getId() == id).findFirst();
    }

    public void ajouterUtilisateur(Utilisateur u) {
        utilisateurs.add(u);
    }

    public boolean supprimerUtilisateur(int id) {
        return utilisateurs.removeIf(u -> u.getId() == id);
    }

    public int genererNouvelId() {
        return utilisateurs.stream().mapToInt(Utilisateur::getId).max().orElse(0) + 1;
    }
}

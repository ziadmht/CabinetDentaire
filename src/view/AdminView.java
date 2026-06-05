package view;

import controller.AuthController;
import controller.PatientController;
import model.Utilisateur;
import model.Patient;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Vue Admin - Gestion complète des utilisateurs et du système
 */
public class AdminView {
    private Utilisateur admin;
    private AuthController authController;
    private PatientController patientController;
    private Scanner scanner;
    private boolean running;

    public AdminView(Utilisateur admin, AuthController authController, Scanner scanner) {
        this.admin = admin;
        this.authController = authController;
        this.patientController = new PatientController();
        this.scanner = scanner;
        this.running = true;
    }

    public void afficherMenu() {
        System.out.println("\n✓ Bienvenue " + admin.getNom() + " (Admin)");
        
        while (running) {
            afficherMenuPrincipal();
        }
    }

    private void afficherMenuPrincipal() {
        System.out.println("\n┌────────── MENU ADMIN ──────────┐");
        System.out.println("│ 1. Gérer les utilisateurs          │");
        System.out.println("│ 2. Gérer les patients               │");
        System.out.println("│ 3. Voir les statistiques           │");
        System.out.println("│ 4. Déconnexion                      │");
        System.out.println("└────────────────────────┘");
        System.out.print("Choix: ");

        String choix = scanner.nextLine().trim();
        switch (choix) {
            case "1" -> gererUtilisateurs();
            case "2" -> gererPatients();
            case "3" -> afficherStatistiques();
            case "4" -> deconnecter();
            default -> System.out.println("✗ Choix invalide");
        }
    }

    private void gererUtilisateurs() {
        boolean gestion = true;
        while (gestion) {
            System.out.println("\n--- Gestion des Utilisateurs ---");
            System.out.println("1. Ajouter un utilisateur");
            System.out.println("2. Voir tous les utilisateurs");
            System.out.println("3. Supprimer un utilisateur");
            System.out.println("4. Retour");
            System.out.print("Choix: ");

            String choix = scanner.nextLine().trim();
            switch (choix) {
                case "1" -> ajouterUtilisateur();
                case "2" -> afficherUtilisateurs();
                case "3" -> supprimerUtilisateur();
                case "4" -> gestion = false;
                default -> System.out.println("✗ Choix invalide");
            }
        }
    }

    private void ajouterUtilisateur() {
        System.out.println("\n--- Ajouter un Utilisateur ---");
        System.out.print("Nom: ");
        String nom = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Mot de passe: ");
        String password = scanner.nextLine().trim();

        Utilisateur nouvelUtilisateur = new Utilisateur(nom, email, password);
        nouvelUtilisateur.setId(authController.genererNouvelId());
        nouvelUtilisateur.setCreePar(admin.getNom());
        authController.ajouterUtilisateur(nouvelUtilisateur);
        System.out.println("✓ Utilisateur ajouté avec succès");
    }

    private void afficherUtilisateurs() {
        List<Utilisateur> utilisateurs = authController.getTousLesUtilisateurs();
        if (utilisateurs.isEmpty()) {
            System.out.println("✗ Aucun utilisateur");
            return;
        }
        System.out.println("\n--- Liste des Utilisateurs ---");
        utilisateurs.forEach(u -> System.out.println("  ID: " + u.getId() + " | " + u.getNom() + " (" + u.getEmail() + ")"));
    }

    private void supprimerUtilisateur() {
        System.out.print("\nID de l'utilisateur à supprimer: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            if (authController.supprimerUtilisateur(id)) {
                System.out.println("✓ Utilisateur supprimé");
            } else {
                System.out.println("✗ Utilisateur non trouvé");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ ID invalide");
        }
    }

    private void gererPatients() {
        boolean gestion = true;
        while (gestion) {
            System.out.println("\n--- Gestion des Patients ---");
            System.out.println("1. Voir tous les patients");
            System.out.println("2. Nombre total de patients");
            System.out.println("3. Retour");
            System.out.print("Choix: ");

            String choix = scanner.nextLine().trim();
            switch (choix) {
                case "1" -> afficherPatients();
                case "2" -> System.out.println("Total patients: " + patientController.getTotalPatients());
                case "3" -> gestion = false;
                default -> System.out.println("✗ Choix invalide");
            }
        }
    }

    private void afficherPatients() {
        List<Patient> patients = patientController.getAllPatients();
        if (patients.isEmpty()) {
            System.out.println("✗ Aucun patient enregistré");
            return;
        }
        System.out.println("\n--- Liste des Patients ---");
        patients.forEach(p -> System.out.println("  ID: " + p.getId() + " | " + p.getNom() + " " + p.getPrenom()));
    }

    private void afficherStatistiques() {
        System.out.println("\n--- STATISTIQUES DU SYSTÈME ---");
        System.out.println("✓ Nombre total d'utilisateurs: " + authController.getTousLesUtilisateurs().size());
        System.out.println("✓ Nombre total de patients: " + patientController.getTotalPatients());
        System.out.println("✓ Système opérationnel");
    }

    private void deconnecter() {
        System.out.println("✓ Déconnexion réussie");
        running = false;
    }
}

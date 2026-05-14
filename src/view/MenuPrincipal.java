package view;

import controller.AuthController;
import model.Utilisateur;
import java.util.Scanner;

public class MenuPrincipal {

    private final AuthController authController;
    private final Scanner scanner;
    private boolean running;

    public MenuPrincipal(AuthController authController, Scanner scanner) {
        this.authController = authController;
        this.scanner = scanner;
        this.running = true;
    }

    public void demarrer() {
        afficherBienvenue();
        while (running) {
            afficherMenu();
        }
    }

    private void afficherBienvenue() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║          CABINET DENTAIRE                ║");
        System.out.println("║      Système de Gestion - v1.0           ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }

    private void afficherMenu() {
        System.out.println("\n┌──────────────────────────────────────────┐");
        System.out.println("│             MENU PRINCIPAL               │");
        System.out.println("├──────────────────────────────────────────┤");
        System.out.println("│   1. Connexion                           │");
        System.out.println("│   2. Quitter                             │");
        System.out.println("└──────────────────────────────────────────┘");
        System.out.print("Votre choix : ");

        String choix = scanner.nextLine().trim();
        switch (choix) {
            case "1" -> seConnecter();
            case "2" -> quitter();
            default  -> System.out.println("  Choix invalide. Entrez 1 ou 2.");
        }
    }

    private void seConnecter() {
        System.out.println("\n--- CONNEXION ---");
        System.out.print("Email         : ");
        String email = scanner.nextLine().trim();
        System.out.print("Mot de passe  : ");
        String password = scanner.nextLine().trim();

        if (email.isEmpty() || password.isEmpty()) {
            System.out.println("  Email et mot de passe obligatoires.");
            return;
        }

        Utilisateur utilisateur = authController.login(email, password);

        if (utilisateur == null) {
            System.out.println("  Identifiants incorrects.");
        } else {
            System.out.println("\n  Connexion reussie. Bienvenue, " + utilisateur.getNom() + " !");
            redirigerVersVue(utilisateur);
        }
    }

    private void redirigerVersVue(Utilisateur utilisateur) {
        if (utilisateur.hasPrivilege("ALL_PRIVILEGES") || utilisateur.hasPrivilege("CREATE_USER")) {
            new AdminView(utilisateur, authController, scanner).afficherMenu();
        } else if (utilisateur.hasPrivilege("CREATE_CONSULTATION") || utilisateur.hasPrivilege("VIEW_PATIENT")) {
            new MedecinView(utilisateur, scanner).afficherMenu();
        } else if (utilisateur.hasPrivilege("CREATE_RDV") || utilisateur.hasPrivilege("CREATE_PATIENT")) {
            new SecretaireView(utilisateur, scanner).afficherMenu();
        } else {
            System.out.println("  Aucun role reconnu. Contactez l'administrateur.");
        }
    }

    private void quitter() {
        System.out.println("\nAu revoir ! A bientot.");
        running = false;
    }
}

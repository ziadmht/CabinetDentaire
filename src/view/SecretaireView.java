package view;

import model.Role;
import model.Utilisateur;
import java.util.Scanner;

public class SecretaireView {

    private final Utilisateur secretaire;
    private final Scanner scanner;
    private boolean connected;

    public SecretaireView(Utilisateur secretaire, Scanner scanner) {
        this.secretaire = secretaire;
        this.scanner = scanner;
        this.connected = true;
    }

    public void afficherMenu() {
        while (connected) {
            System.out.println("\n┌──────────────────────────────────────────┐");
            System.out.println("│           ESPACE SECRETAIRE              │");
            System.out.printf( "│   %-39s│%n", secretaire.getNom());
            System.out.println("├──────────────────────────────────────────┤");
            System.out.println("│   1. Mon profil                          │");
            System.out.println("│   2. Mes roles et privileges             │");
            System.out.println("│   3. Gestion patients          [J2] ⏳   │");
            System.out.println("│   4. Rendez-vous               [J2] ⏳   │");
            System.out.println("│   5. Dossiers medicaux         [J2] ⏳   │");
            System.out.println("│   6. Factures                  [J2] ⏳   │");
            System.out.println("│   7. Notifications             [J2] ⏳   │");
            System.out.println("│   8. Tableau de bord           [J2] ⏳   │");
            System.out.println("│   0. Deconnexion                         │");
            System.out.println("└──────────────────────────────────────────┘");
            System.out.print("Votre choix : ");

            String choix = scanner.nextLine().trim();
            switch (choix) {
                case "1" -> monProfil();
                case "2" -> mesRoles();
                case "3", "4", "5", "6", "7", "8" -> moduleEnAttente();
                case "0" -> seDeconnecter();
                default  -> System.out.println("  Choix invalide.");
            }
        }
    }

    private void monProfil() {
        System.out.println("\n=== MON PROFIL SECRETAIRE ===");
        System.out.println("  Nom      : " + secretaire.getNom());
        System.out.println("  Email    : " + secretaire.getEmail());
        System.out.println("  Roles    : " + secretaire.getRoles().stream().map(Role::getLibelle).toList());
        System.out.println("  Cree le  : " + secretaire.getDateCreation());
        System.out.println("  Cree par : " + secretaire.getCreePar());
        pauserEcran();
    }

    private void mesRoles() {
        System.out.println("\n=== MES ROLES & PRIVILEGES ===");
        if (secretaire.getRoles().isEmpty()) {
            System.out.println("  Aucun role assigne.");
        } else {
            for (Role role : secretaire.getRoles()) {
                System.out.println("  Role : " + role.getLibelle());
                role.getPrivileges().forEach(p -> System.out.println("    - " + p));
            }
        }
        pauserEcran();
    }

    private void moduleEnAttente() {
        System.out.println("\n  [J2] Module en attente d'integration.");
        System.out.println("       Classes Patient, RendezVous, Facture — en cours (Ziad).");
        System.out.println("       Acces DAO — en cours (Yasser).");
        pauserEcran();
    }

    private void seDeconnecter() {
        System.out.println("  Deconnexion de " + secretaire.getNom() + ". A bientot !");
        connected = false;
    }

    private void pauserEcran() {
        System.out.print("\n  [Appuyez sur Entree pour continuer...]");
        scanner.nextLine();
    }
}

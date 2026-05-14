package view;

import model.Role;
import model.Utilisateur;
import java.util.Scanner;

public class MedecinView {

    private final Utilisateur medecin;
    private final Scanner scanner;
    private boolean connected;

    public MedecinView(Utilisateur medecin, Scanner scanner) {
        this.medecin = medecin;
        this.scanner = scanner;
        this.connected = true;
    }

    public void afficherMenu() {
        while (connected) {
            System.out.println("\n┌──────────────────────────────────────────┐");
            System.out.println("│            ESPACE MEDECIN                │");
            System.out.printf( "│   Dr. %-35s│%n", medecin.getNom());
            System.out.println("├──────────────────────────────────────────┤");
            System.out.println("│   1. Mon profil                          │");
            System.out.println("│   2. Mes roles et privileges             │");
            System.out.println("│   3. Dossiers medicaux         [J2] ⏳   │");
            System.out.println("│   4. Mes consultations         [J2] ⏳   │");
            System.out.println("│   5. Mes ordonnances           [J2] ⏳   │");
            System.out.println("│   6. Mon agenda                [J2] ⏳   │");
            System.out.println("│   7. Mes statistiques          [J2] ⏳   │");
            System.out.println("│   0. Deconnexion                         │");
            System.out.println("└──────────────────────────────────────────┘");
            System.out.print("Votre choix : ");

            String choix = scanner.nextLine().trim();
            switch (choix) {
                case "1" -> monProfil();
                case "2" -> mesRoles();
                case "3", "4", "5", "6", "7" -> moduleEnAttente();
                case "0" -> seDeconnecter();
                default  -> System.out.println("  Choix invalide.");
            }
        }
    }

    private void monProfil() {
        System.out.println("\n=== MON PROFIL MEDECIN ===");
        System.out.println("  Nom      : " + medecin.getNom());
        System.out.println("  Email    : " + medecin.getEmail());
        System.out.println("  Roles    : " + medecin.getRoles().stream().map(Role::getLibelle).toList());
        System.out.println("  Cree le  : " + medecin.getDateCreation());
        System.out.println("  Cree par : " + medecin.getCreePar());
        pauserEcran();
    }

    private void mesRoles() {
        System.out.println("\n=== MES ROLES & PRIVILEGES ===");
        if (medecin.getRoles().isEmpty()) {
            System.out.println("  Aucun role assigne.");
        } else {
            for (Role role : medecin.getRoles()) {
                System.out.println("  Role : " + role.getLibelle());
                role.getPrivileges().forEach(p -> System.out.println("    - " + p));
            }
        }
        pauserEcran();
    }

    private void moduleEnAttente() {
        System.out.println("\n  [J2] Module en attente d'integration.");
        System.out.println("       Classes Medecin, Patient, DossierMedical — disponibles (Ziad).");
        System.out.println("       Acces DAO — en cours (Yasser).");
        pauserEcran();
    }

    private void seDeconnecter() {
        System.out.println("  Deconnexion de Dr. " + medecin.getNom() + ". A bientot !");
        connected = false;
    }

    private void pauserEcran() {
        System.out.print("\n  [Appuyez sur Entree pour continuer...]");
        scanner.nextLine();
    }
}

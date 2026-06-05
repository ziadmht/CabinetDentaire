package view;

import controller.PatientController;
import controller.RdvController;
import controller.FactureController;
import model.Utilisateur;
import model.Patient;
import model.Rdv;
import model.Facture;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

/**
 * Vue Secrétaire - Gestion des patients, RDV et factures
 */
public class SecretaireView {
    private Utilisateur secretaire;
    private PatientController patientController;
    private RdvController rdvController;
    private FactureController factureController;
    private Scanner scanner;
    private boolean running;

    public SecretaireView(Utilisateur secretaire, Scanner scanner) {
        this.secretaire = secretaire;
        this.patientController = new PatientController();
        this.rdvController = new RdvController();
        this.factureController = new FactureController();
        this.scanner = scanner;
        this.running = true;
    }

    public void afficherMenu() {
        System.out.println("\n✓ Bienvenue " + secretaire.getNom());
        
        while (running) {
            afficherMenuPrincipal();
        }
    }

    private void afficherMenuPrincipal() {
        System.out.println("\n┌───── MENU SECRÉTAIRE ─────┐");
        System.out.println("│ 1. Gestion des patients        │");
        System.out.println("│ 2. Gestion des RDV             │");
        System.out.println("│ 3. Gestion des factures        │");
        System.out.println("│ 4. Dashboard                   │");
        System.out.println("│ 5. Déconnexion                 │");
        System.out.println("└───────────────────────┘");
        System.out.print("Choix: ");

        String choix = scanner.nextLine().trim();
        switch (choix) {
            case "1" -> gererPatients();
            case "2" -> gererRdv();
            case "3" -> gererFactures();
            case "4" -> afficherDashboard();
            case "5" -> deconnecter();
            default -> System.out.println("✗ Choix invalide");
        }
    }

    private void gererPatients() {
        boolean gestion = true;
        while (gestion) {
            System.out.println("\n--- Gestion des Patients ---");
            System.out.println("1. Ajouter un patient");
            System.out.println("2. Voir tous les patients");
            System.out.println("3. Rechercher un patient");
            System.out.println("4. Retour");
            System.out.print("Choix: ");

            String choix = scanner.nextLine().trim();
            switch (choix) {
                case "1" -> ajouterPatient();
                case "2" -> afficherPatients();
                case "3" -> rechercherPatient();
                case "4" -> gestion = false;
                default -> System.out.println("✗ Choix invalide");
            }
        }
    }

    private void ajouterPatient() {
        System.out.println("\n--- Ajouter un Patient ---");
        System.out.print("Nom: ");
        String nom = scanner.nextLine().trim();
        System.out.print("Prénom: ");
        String prenom = scanner.nextLine().trim();
        System.out.print("Téléphone: ");
        String telephone = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        patientController.createPatient(nom, prenom, LocalDate.now(), telephone, email);
    }

    private void afficherPatients() {
        List<Patient> patients = patientController.getAllPatients();
        if (patients.isEmpty()) {
            System.out.println("\n✗ Aucun patient");
            return;
        }
        System.out.println("\n--- PATIENTS ---");
        patients.forEach(p -> System.out.println("  ID: " + p.getId() + " | " + p.getNom() + " " + p.getPrenom() + " | " + p.getTelephone()));
    }

    private void rechercherPatient() {
        System.out.print("\nNom du patient: ");
        String nom = scanner.nextLine().trim();
        List<Patient> patients = patientController.searchPatientsByNom(nom);
        
        if (patients.isEmpty()) {
            System.out.println("✗ Patient non trouvé");
        } else {
            patients.forEach(p -> System.out.println("  ID: " + p.getId() + " | " + p.getNom() + " " + p.getPrenom()));
        }
    }

    private void gererRdv() {
        boolean gestion = true;
        while (gestion) {
            System.out.println("\n--- Gestion des RDV ---");
            System.out.println("1. Voir tous les RDV");
            System.out.println("2. RDV du jour");
            System.out.println("3. RDV en attente");
            System.out.println("4. Retour");
            System.out.print("Choix: ");

            String choix = scanner.nextLine().trim();
            switch (choix) {
                case "1" -> afficherTousRdv();
                case "2" -> afficherRdvDuJour();
                case "3" -> afficherRdvEnAttente();
                case "4" -> gestion = false;
                default -> System.out.println("✗ Choix invalide");
            }
        }
    }

    private void afficherTousRdv() {
        List<Rdv> rdvs = rdvController.getAllRdv();
        if (rdvs.isEmpty()) {
            System.out.println("\n✗ Aucun RDV");
            return;
        }
        System.out.println("\n--- TOUS LES RDV ---");
        rdvs.forEach(r -> System.out.println("  ID: " + r.getId() + " | " + r.getDateRdv() + " | Statut: " + r.getStatut()));
    }

    private void afficherRdvDuJour() {
        List<Rdv> rdvs = rdvController.getRdvOfToday();
        System.out.println("\n--- RDV DU JOUR (" + rdvController.countRdvToday() + ") ---");
        rdvs.forEach(r -> System.out.println("  ID: " + r.getId() + " | " + r.getDateRdv()));
    }

    private void afficherRdvEnAttente() {
        List<Rdv> rdvs = rdvController.getRdvEnAttente();
        if (rdvs.isEmpty()) {
            System.out.println("\n✓ Aucun RDV en attente");
            return;
        }
        System.out.println("\n--- RDV EN ATTENTE ---");
        rdvs.forEach(r -> System.out.println("  ID: " + r.getId() + " | " + r.getDateRdv()));
    }

    private void gererFactures() {
        boolean gestion = true;
        while (gestion) {
            System.out.println("\n--- Gestion des Factures ---");
            System.out.println("1. Voir toutes les factures");
            System.out.println("2. Factures payées");
            System.out.println("3. Factures en attente");
            System.out.println("4. Revenus totaux");
            System.out.println("5. Retour");
            System.out.print("Choix: ");

            String choix = scanner.nextLine().trim();
            switch (choix) {
                case "1" -> afficherToutesFactures();
                case "2" -> afficherFacturesPayees();
                case "3" -> afficherFacturesEnAttente();
                case "4" -> afficherRevenus();
                case "5" -> gestion = false;
                default -> System.out.println("✗ Choix invalide");
            }
        }
    }

    private void afficherToutesFactures() {
        List<Facture> factures = factureController.getAllFactures();
        if (factures.isEmpty()) {
            System.out.println("\n✗ Aucune facture");
            return;
        }
        System.out.println("\n--- TOUTES LES FACTURES ---");
        factures.forEach(f -> System.out.println("  ID: " + f.getId() + " | Montant: " + f.getMontantTotal() + " DH | Statut: " + f.getStatut()));
    }

    private void afficherFacturesPayees() {
        List<Facture> factures = factureController.getFacturesPayees();
        System.out.println("\n--- FACTURES PAYÉES (" + factureController.countFacturesPayees() + ") ---");
        factures.forEach(f -> System.out.println("  ID: " + f.getId() + " | " + f.getMontantTotal() + " DH"));
    }

    private void afficherFacturesEnAttente() {
        List<Facture> factures = factureController.getFacturesEnAttente();
        if (factures.isEmpty()) {
            System.out.println("\n✓ Aucune facture en attente");
            return;
        }
        System.out.println("\n--- FACTURES EN ATTENTE ---");
        factures.forEach(f -> System.out.println("  ID: " + f.getId() + " | " + f.getMontantTotal() + " DH"));
    }

    private void afficherRevenus() {
        double total = factureController.getTotalRevenue();
        double pending = factureController.getPendingAmount();
        System.out.println("\n--- REVENUS ---");
        System.out.println("✓ Total payé: " + total + " DH");
        System.out.println("⚠ En attente: " + pending + " DH");
    }

    private void afficherDashboard() {
        System.out.println("\n=== DASHBOARD ====");
        System.out.println("✓ Patients: " + patientController.getTotalPatients());
        System.out.println("✓ RDV aujourd'hui: " + rdvController.countRdvToday());
        System.out.println("✓ Factures payées: " + factureController.countFacturesPayees());
        System.out.println("✓ Revenus: " + factureController.getTotalRevenue() + " DH");
    }

    private void deconnecter() {
        System.out.println("✓ Déconnexion réussie");
        running = false;
    }
}

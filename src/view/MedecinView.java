package view;

import controller.ConsultationController;
import controller.PatientController;
import model.Utilisateur;
import model.Patient;
import model.Consultation;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

/**
 * Vue Médecin - Gestion des consultations et dossiers patients
 */
public class MedecinView {
    private Utilisateur medecin;
    private ConsultationController consultationController;
    private PatientController patientController;
    private Scanner scanner;
    private boolean running;

    public MedecinView(Utilisateur medecin, Scanner scanner) {
        this.medecin = medecin;
        this.consultationController = new ConsultationController();
        this.patientController = new PatientController();
        this.scanner = scanner;
        this.running = true;
    }

    public void afficherMenu() {
        System.out.println("\n✓ Bienvenue Dr. " + medecin.getNom());
        
        while (running) {
            afficherMenuPrincipal();
        }
    }

    private void afficherMenuPrincipal() {
        System.out.println("\n┌─────── MENU MÉDECIN ───────┐");
        System.out.println("│ 1. Voir mon profil               │");
        System.out.println("│ 2. Consulter patients            │");
        System.out.println("│ 3. Créer une consultation        │");
        System.out.println("│ 4. Mes consultations             │");
        System.out.println("│ 5. Déconnexion                   │");
        System.out.println("└───────────────────────┘");
        System.out.print("Choix: ");

        String choix = scanner.nextLine().trim();
        switch (choix) {
            case "1" -> afficherProfil();
            case "2" -> consulterPatients();
            case "3" -> creerConsultation();
            case "4" -> afficherMesConsultations();
            case "5" -> deconnecter();
            default -> System.out.println("✗ Choix invalide");
        }
    }

    private void afficherProfil() {
        System.out.println("\n--- MON PROFIL ---");
        System.out.println("Nom: " + medecin.getNom());
        System.out.println("Email: " + medecin.getEmail());
        System.out.println("ID: " + medecin.getId());
        System.out.println("Créé par: " + medecin.getCreePar());
    }

    private void consulterPatients() {
        List<Patient> patients = patientController.getAllPatients();
        if (patients.isEmpty()) {
            System.out.println("\n✗ Aucun patient enregistré");
            return;
        }
        System.out.println("\n--- PATIENTS DISPONIBLES ---");
        patients.forEach(p -> System.out.println("  ID: " + p.getId() + " | " + p.getNom() + " " + p.getPrenom() + " | Tel: " + p.getTelephone()));
    }

    private void creerConsultation() {
        System.out.println("\n--- Créer une Consultation ---");
        System.out.print("ID du patient: ");
        try {
            int patientId = Integer.parseInt(scanner.nextLine().trim());
            Patient patient = patientController.getPatientById(patientId);
            
            if (patient == null) {
                System.out.println("✗ Patient non trouvé");
                return;
            }
            
            System.out.print("Diagnostic: ");
            String diagnostic = scanner.nextLine().trim();
            
            System.out.print("Observations: ");
            String observations = scanner.nextLine().trim();
            
            Consultation consultation = new Consultation();
            consultation.setPatientId(patientId);
            consultation.setMedecinId(medecin.getId());
            consultation.setDiagnostic(diagnostic);
            consultation.setObservations(observations);
            consultation.setDateConsultation(LocalDateTime.now());
            
            consultationController.createConsultation(consultation);
            System.out.println("✓ Consultation créée avec succès");
        } catch (NumberFormatException e) {
            System.out.println("✗ ID invalide");
        }
    }

    private void afficherMesConsultations() {
        List<Consultation> consultations = consultationController.getConsultationsByMedecin(medecin.getId());
        if (consultations.isEmpty()) {
            System.out.println("\n✗ Aucune consultation");
            return;
        }
        System.out.println("\n--- MES CONSULTATIONS ---");
        consultations.forEach(c -> System.out.println("  ID: " + c.getId() + " | Patient: " + c.getPatientId() + " | " + c.getDateConsultation()));
    }

    private void deconnecter() {
        System.out.println("✓ Déconnexion réussie");
        running = false;
    }
}

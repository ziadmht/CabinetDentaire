import controller.AuthController;
import model.Admin;
import model.Role;
import model.Utilisateur;
import view.MenuPrincipal;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Role superAdminRole = new Role("SUPER_ADMIN",
                List.of("ALL_PRIVILEGES", "CREATE_USER", "DELETE_USER", "BACKUP", "RESTORE"));
        Role adminRole = new Role("ADMIN",
                List.of("CREATE_USER", "VIEW_STATS"));
        Role medecinRole = new Role("MEDECIN",
                List.of("VIEW_PATIENT", "CREATE_CONSULTATION", "CREATE_ORDONNANCE"));
        Role secretaireRole = new Role("SECRETAIRE",
                List.of("CREATE_PATIENT", "CREATE_RDV", "CREATE_FACTURE"));

        superAdminRole.setId(1);
        adminRole.setId(2);
        medecinRole.setId(3);
        secretaireRole.setId(4);

        Admin superAdmin = new Admin("Admin Global", "admin@cabinet.com", "admin123", "SUPER_ADMIN", "IT");
        superAdmin.setId(1);
        superAdmin.setCreePar("System");
        superAdmin.addRole(superAdminRole);

        Utilisateur medecin = new Utilisateur("Dr. Ben Ali", "medecin@cabinet.com", "medecin123");
        medecin.setId(2);
        medecin.setCreePar("admin@cabinet.com");
        medecin.addRole(medecinRole);

        Utilisateur secretaire = new Utilisateur("Yasmine Kadiri", "secretaire@cabinet.com", "sec123");
        secretaire.setId(3);
        secretaire.setCreePar("admin@cabinet.com");
        secretaire.addRole(secretaireRole);

        // --- COMPTE DE TEST FINAL ---
        Admin testUser = new Admin("Compte Test Final", "test@cabinet.com", "test123", "SUPER_ADMIN", "EXAM");
        testUser.setId(99);
        testUser.setCreePar("System");
        testUser.addRole(superAdminRole);

        List<Utilisateur> utilisateurs = new ArrayList<>(List.of(superAdmin, medecin, secretaire, testUser));
        AuthController authController = new AuthController(utilisateurs);

        // --- DONNÉES DE TEST RÉDÉFINIES (SIMULATION RÉELLE) ---
        controller.PatientController pc = new controller.PatientController();
        
        // Patients avec dossiers complets
        pc.createPatient("El Mansouri", "Youssef", java.time.LocalDate.of(1980, 3, 12), "0611223344", "youssef@gmail.com");
        pc.createPatient("Chami", "Nadia", java.time.LocalDate.of(1995, 7, 25), "0655667788", "nadia@chami.ma");
        pc.createPatient("Tahiri", "Omar", java.time.LocalDate.of(1972, 11, 30), "0699001122", "omar.t@outlook.fr");
        pc.createPatient("Idrissi", "Salma", java.time.LocalDate.of(2001, 1, 5), "0644332211", "salma.idrissi@gmail.com");
        pc.createPatient("Alaoui", "Amine", java.time.LocalDate.of(1988, 9, 18), "0677889900", "amine.alaoui@yahoo.fr");

        controller.RdvController rdvController = new controller.RdvController();
        // Ajouter quelques RDV programmés
        for(int i=0; i<3; i++) {
            model.Rdv r = new model.Rdv();
            r.setMotif(i == 0 ? "Controle" : (i == 1 ? "Detartrage" : "Extraction"));
            r.setDateRdv(java.time.LocalDateTime.now().plusDays(i+1).withHour(9+i).withMinute(0));
            r.setStatut("CONFIRME");
            rdvController.createRdv(r);
        }

        // Lancement de l'interface graphique Swing
        javax.swing.SwingUtilities.invokeLater(() -> {
            new view.LoginViewSwing(authController).setVisible(true);
        });
    }
}

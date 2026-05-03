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

        // ── Création des rôles ──────────────────────────────────────────────────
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

        // ── Création des utilisateurs de test ───────────────────────────────────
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

        // ── Initialisation du contrôleur ────────────────────────────────────────
        List<Utilisateur> utilisateurs = new ArrayList<>(List.of(superAdmin, medecin, secretaire));
        AuthController authController = new AuthController(utilisateurs);

        // ── Lancement de l'application ──────────────────────────────────────────
        Scanner scanner = new Scanner(System.in);
        new MenuPrincipal(authController, scanner).demarrer();
        scanner.close();
    }
}

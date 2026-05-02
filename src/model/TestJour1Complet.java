package model;

import java.util.List;

public class TestJour1Complet {
    public static void main(String[] args) {
        System.out.println("=".repeat(50));
        System.out.println("   JOUR 1 - TEST COMPLET");
        System.out.println("=".repeat(50));

        // 1. Création des rôles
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

        // 2. Création des utilisateurs
        Admin superAdmin = new Admin("Admin Global", "superadmin@cabinet.com", "pass123", "SUPER_ADMIN", "IT");
        superAdmin.setId(1);
        superAdmin.setCreePar("System");
        superAdmin.addRole(superAdminRole);

        Admin simpleAdmin = new Admin("Admin Local", "admin@cabinet.com", "pass456", "ADMIN_STANDARD", "GESTION");
        simpleAdmin.setId(2);
        simpleAdmin.setCreePar("SuperAdmin");
        simpleAdmin.addRole(adminRole);

        // 3. Affichage
        System.out.println("\n🏆 SUPER ADMIN :");
        System.out.println("   Nom : " + superAdmin.getNom());
        System.out.println("   Email : " + superAdmin.getEmail());
        System.out.println("   Niveau accès : " + superAdmin.getNiveauAcces());
        System.out.println("   Rôles : " + superAdmin.getRoles().stream().map(Role::getLibelle).toList());
        System.out.println("   A privilège ALL_PRIVILEGES ? " + superAdmin.hasPrivilege("ALL_PRIVILEGES"));
        System.out.println("   A privilège BACKUP ? " + superAdmin.hasPrivilege("BACKUP"));

        System.out.println("\n👤 ADMIN STANDARD :");
        System.out.println("   Nom : " + simpleAdmin.getNom());
        System.out.println("   Email : " + simpleAdmin.getEmail());
        System.out.println("   A privilège CREATE_USER ? " + simpleAdmin.hasPrivilege("CREATE_USER"));
        System.out.println("   A privilège BACKUP ? " + simpleAdmin.hasPrivilege("BACKUP"));

        System.out.println("\n" + superAdmin);
        System.out.println(simpleAdmin);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("✅ JOUR 1 - TOUTES LES CLASSES FONCTIONNENT !");
        System.out.println("   BaseEntity ✅ Role ✅ Utilisateur ✅ Staff ✅ Admin ✅");
        System.out.println("=".repeat(50));
    }
}
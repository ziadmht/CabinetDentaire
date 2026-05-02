package model;

import java.util.List;

public class TestUtilisateur {
    public static void main(String[] args) {
        System.out.println("=== TEST Utilisateur ===\n");

        // Création des rôles
        Role adminRole = new Role("ADMIN", List.of("CREATE_USER", "DELETE_USER", "BACKUP"));
        Role medecinRole = new Role("MEDECIN", List.of("VIEW_PATIENT", "CREATE_CONSULTATION"));

        adminRole.setId(1);
        adminRole.setCreePar("System");
        medecinRole.setId(2);
        medecinRole.setCreePar("System");

        // Création d'un utilisateur (Admin)
        Utilisateur adminUser = new Utilisateur("Dr Dupont", "dupont@cabinet.com", "pass123");
        adminUser.setId(1);
        adminUser.setCreePar("System");
        adminUser.addRole(adminRole);
        adminUser.addRole(medecinRole);  // Ajoute aussi rôle médecin

        // Affichage
        System.out.println("Utilisateur : " + adminUser.getNom());
        System.out.println("Email : " + adminUser.getEmail());
        System.out.println("Rôles : " + adminUser.getRoles().stream().map(Role::getLibelle).toList());
        System.out.println("\nPrivilèges :");
        System.out.println("  - CREATE_USER ? " + adminUser.hasPrivilege("CREATE_USER"));
        System.out.println("  - DELETE_USER ? " + adminUser.hasPrivilege("DELETE_USER"));
        System.out.println("  - VIEW_PATIENT ? " + adminUser.hasPrivilege("VIEW_PATIENT"));
        System.out.println("  - CREATE_CONSULTATION ? " + adminUser.hasPrivilege("CREATE_CONSULTATION"));
        System.out.println("  - MODIFY_ROLE ? " + adminUser.hasPrivilege("MODIFY_ROLE"));

        System.out.println("\n" + adminUser);
    }
}
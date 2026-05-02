package model;

import java.util.List;

public class TestRole {
    public static void main(String[] args) {
        System.out.println("=== TEST Role ===\n");

        // Création d'un rôle ADMIN avec privilèges
        List<String> adminPrivileges = List.of(
                "CREATE_USER", "DELETE_USER", "BACKUP_DATA", "VIEW_ALL_STATS"
        );

        Role adminRole = new Role("ADMIN", adminPrivileges);
        adminRole.setId(1);
        adminRole.setCreePar("System");

        System.out.println("Rôle créé : " + adminRole.getLibelle());
        System.out.println("Privilèges : " + adminRole.getPrivileges());
        System.out.println("A le privilège 'CREATE_USER' ? " + adminRole.hasPrivilege("CREATE_USER"));
        System.out.println("A le privilège 'DELETE_USER' ? " + adminRole.hasPrivilege("DELETE_USER"));
        System.out.println("A le privilège 'MODIFY_ROLE' ? " + adminRole.hasPrivilege("MODIFY_ROLE"));

        // Ajout d'un privilège dynamiquement
        adminRole.addPrivilege("MODIFY_ROLE");
        System.out.println("\n--- Après ajout de MODIFY_ROLE ---");
        System.out.println("A le privilège 'MODIFY_ROLE' ? " + adminRole.hasPrivilege("MODIFY_ROLE"));
        System.out.println("Privilèges complets : " + adminRole.getPrivileges());

        System.out.println("\n" + adminRole);

        // Test avec un rôle MÉDECIN
        System.out.println("\n--- Rôle MÉDECIN ---");
        Role medecinRole = new Role("MEDECIN", List.of("VIEW_PATIENT", "CREATE_CONSULTATION"));
        medecinRole.setId(2);
        medecinRole.setCreePar("Admin");

        System.out.println("Médecin peut VIEW_PATIENT ? " + medecinRole.hasPrivilege("VIEW_PATIENT"));
        System.out.println("Médecin peut DELETE_USER ? " + medecinRole.hasPrivilege("DELETE_USER"));
    }
}
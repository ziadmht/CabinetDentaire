package model;

import java.util.List;

public class TestStaff {
    public static void main(String[] args) {
        System.out.println("=== TEST Staff ===\n");

        // Création d'un rôle Médecin
        Role medecinRole = new Role("MEDECIN", List.of("VIEW_PATIENT", "CREATE_CONSULTATION", "CREATE_ORDONNANCE"));
        medecinRole.setId(1);
        medecinRole.setCreePar("Admin");

        // Création d'un Staff (on ne peut pas instancier Staff directement car abstrait)
        // On va créer une classe anonyme pour tester
        Staff staff = new Staff("Dr Bernard", "bernard@cabinet.com", "pass123", "EMP-001", "0612345678") {};
        staff.setId(1);
        staff.setCreePar("Admin");
        staff.setAdresse("15 Rue de la Santé, Paris");
        staff.addRole(medecinRole);

        System.out.println("Staff créé : " + staff.getNom());
        System.out.println("Matricule : " + staff.getMatricule());
        System.out.println("Téléphone : " + staff.getTelephone());
        System.out.println("Adresse : " + staff.getAdresse());
        System.out.println("Email : " + staff.getEmail());
        System.out.println("Rôles : " + staff.getRoles().stream().map(Role::getLibelle).toList());
        System.out.println("A privilège VIEW_PATIENT ? " + staff.hasPrivilege("VIEW_PATIENT"));

        System.out.println("\n" + staff);
    }
}
package model;
import java.util.Scanner;
public class TestBaseEntity {
    public static void main(String[] args) {
        BaseEntity entity = new BaseEntity(1, "Ziad") {};

        System.out.println("=== TEST BaseEntity ===");
        System.out.println("ID: " + entity.getId());
        System.out.println("Créé par: " + entity.getCreePar());
        System.out.println("Date création: " + entity.getDateCreation());

        // Simuler une modification
        entity.updateModification("Yasser");
        System.out.println("\n--- Après modification ---");
        System.out.println("Modifié par: " + entity.getModifiePar());
        System.out.println("Date modification: " + entity.getDateDerniereModification());

        System.out.println("\n" + entity);
    }
}


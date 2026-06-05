package dao.impl;

import model.Patient;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DAO pour gérer les Patients
 * Hérite d'AbstractDAO
 */
public class PatientDAO extends AbstractDAO<Patient> {
    
    /**
     * Recherche un patient par numéro de dossier
     */
    public Patient findByDossierNumber(String dossierNumber) {
        return getStorage().values().stream()
                .filter(p -> p.getNumeroDossier().equals(dossierNumber))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Recherche un patient par email
     */
    public Patient findByEmail(String email) {
        return getStorage().values().stream()
                .filter(p -> p.getEmail() != null && p.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Recherche un patient par numéro de téléphone
     */
    public Patient findByTelephone(String telephone) {
        return getStorage().values().stream()
                .filter(p -> p.getTelephone().equals(telephone))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Recherche les patients par nom
     */
    public List<Patient> findByNom(String nom) {
        return getStorage().values().stream()
                .filter(p -> p.getNom().toLowerCase().contains(nom.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    /**
     * Compte le nombre total de patients
     */
    public int countTotalPatients() {
        return getStorage().size();
    }
}

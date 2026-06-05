package controller;

import dao.impl.PatientDAO;
import model.Patient;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Contrôleur pour la gestion des Patients
 * Gère les opérations CRUD et les recherches
 */
public class PatientController {
    private PatientDAO patientDAO;
    
    public PatientController() {
        this.patientDAO = new PatientDAO();
    }
    
    /**
     * Crée un nouveau patient
     */
    public void createPatient(String nom, String prenom, LocalDate dateNaissance, 
                             String telephone, String email) {
        Patient patient = new Patient(nom, prenom, dateNaissance, telephone, email);
        patient.setNumeroDossier("PAT-" + System.currentTimeMillis());
        patientDAO.save(patient);
        System.out.println("✓ Patient créé avec succès: " + nom);
    }
    
    /**
     * Récupère tous les patients
     */
    public List<Patient> getAllPatients() {
        return patientDAO.findAll();
    }
    
    /**
     * Cherche un patient par ID
     */
    public Patient getPatientById(int id) {
        return patientDAO.findById(id);
    }
    
    /**
     * Cherche un patient par email
     */
    public Patient getPatientByEmail(String email) {
        return patientDAO.findByEmail(email);
    }
    
    /**
     * Cherche les patients par nom
     */
    public List<Patient> searchPatientsByNom(String nom) {
        return patientDAO.findByNom(nom);
    }
    
    /**
     * Met à jour un patient
     */
    public void updatePatient(Patient patient) {
        patientDAO.update(patient);
        System.out.println("✓ Patient mis à jour: " + patient.getNom());
    }
    
    /**
     * Supprime un patient
     */
    public void deletePatient(int patientId) {
        patientDAO.delete(patientId);
        System.out.println("✓ Patient supprimé");
    }
    
    /**
     * Compte le nombre total de patients
     */
    public int getTotalPatients() {
        return patientDAO.countTotalPatients();
    }
}

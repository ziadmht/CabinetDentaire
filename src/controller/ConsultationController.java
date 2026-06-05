package controller;

import dao.impl.ConsultationDAO;
import model.Consultation;
import java.time.LocalDate;
import java.util.List;

/**
 * Contrôleur pour la gestion des Consultations
 */
public class ConsultationController {
    private ConsultationDAO consultationDAO;
    
    public ConsultationController() {
        this.consultationDAO = new ConsultationDAO();
    }
    
    /**
     * Crée une nouvelle consultation
     */
    public void createConsultation(Consultation consultation) {
        consultationDAO.save(consultation);
        System.out.println("✓ Consultation créée avec succès");
    }
    
    /**
     * Récupère toutes les consultations
     */
    public List<Consultation> getAllConsultations() {
        return consultationDAO.findAll();
    }
    
    /**
     * Récupère les consultations d'un patient
     */
    public List<Consultation> getConsultationsByPatient(int patientId) {
        return consultationDAO.findByPatientId(patientId);
    }
    
    /**
     * Récupère les consultations d'un médecin
     */
    public List<Consultation> getConsultationsByMedecin(int medecinId) {
        return consultationDAO.findByMedecinId(medecinId);
    }
    
    /**
     * Récupère les consultations d'une date
     */
    public List<Consultation> getConsultationsByDate(LocalDate date) {
        return consultationDAO.findByDate(date);
    }
    
    /**
     * Compte les consultations du patient
     */
    public int countConsultationsByPatient(int patientId) {
        return consultationDAO.countConsultationsByPatient(patientId);
    }
    
    /**
     * Met à jour une consultation
     */
    public void updateConsultation(Consultation consultation) {
        consultationDAO.update(consultation);
        System.out.println("✓ Consultation mise à jour");
    }
}

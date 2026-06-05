package controller;

import dao.impl.RdvDAO;
import model.Rdv;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Contrôleur pour la gestion des Rendez-vous
 */
public class RdvController {
    private RdvDAO rdvDAO;
    
    public RdvController() {
        this.rdvDAO = new RdvDAO();
    }
    
    /**
     * Crée un nouveau rendez-vous
     */
    public void createRdv(Rdv rdv) {
        rdvDAO.save(rdv);
        System.out.println("✓ Rendez-vous créé avec succès");
    }
    
    /**
     * Récupère tous les RDV
     */
    public List<Rdv> getAllRdv() {
        return rdvDAO.findAll();
    }
    
    /**
     * Récupère les RDV d'un patient
     */
    public List<Rdv> getRdvByPatient(int patientId) {
        return rdvDAO.findByPatientId(patientId);
    }
    
    /**
     * Récupère les RDV d'un médecin
     */
    public List<Rdv> getRdvByMedecin(int medecinId) {
        return rdvDAO.findByMedecinId(medecinId);
    }
    
    /**
     * Récupère les RDV du jour
     */
    public List<Rdv> getRdvOfToday() {
        return rdvDAO.findRdvOfToday();
    }
    
    /**
     * Récupère les RDV en attente
     */
    public List<Rdv> getRdvEnAttente() {
        return rdvDAO.findRdvEnAttente();
    }
    
    /**
     * Confirme un rendez-vous
     */
    public void confirmRdv(int rdvId) {
        Rdv rdv = rdvDAO.findById(rdvId);
        if (rdv != null) {
            rdv.setStatut("CONFIRME");
            rdvDAO.update(rdv);
            System.out.println("✓ RDV confirmé");
        }
    }
    
    /**
     * Annule un rendez-vous
     */
    public void cancelRdv(int rdvId) {
        Rdv rdv = rdvDAO.findById(rdvId);
        if (rdv != null) {
            rdv.setStatut("ANNULE");
            rdvDAO.update(rdv);
            System.out.println("✓ RDV annulé");
        }
    }
    
    /**
     * Compte les RDV du jour
     */
    public int countRdvToday() {
        return rdvDAO.countRdvToday();
    }
}

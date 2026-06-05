package controller;

import dao.impl.FactureDAO;
import model.Facture;
import java.time.LocalDate;
import java.util.List;

/**
 * Contrôleur pour la gestion des Factures
 */
public class FactureController {
    private FactureDAO factureDAO;
    
    public FactureController() {
        this.factureDAO = new FactureDAO();
    }
    
    /**
     * Crée une nouvelle facture
     */
    public void createFacture(Facture facture) {
        factureDAO.save(facture);
        System.out.println("✓ Facture créée avec succès");
    }
    
    /**
     * Récupère toutes les factures
     */
    public List<Facture> getAllFactures() {
        return factureDAO.findAll();
    }
    
    /**
     * Récupère les factures d'un patient
     */
    public List<Facture> getFacturesByPatient(int patientId) {
        return factureDAO.findByPatientId(patientId);
    }
    
    /**
     * Récupère les factures payées
     */
    public List<Facture> getFacturesPayees() {
        return factureDAO.findFacturesPayees();
    }
    
    /**
     * Récupère les factures en attente
     */
    public List<Facture> getFacturesEnAttente() {
        return factureDAO.findFacturesEnAttente();
    }
    
    /**
     * Récupère les factures d'une date
     */
    public List<Facture> getFacturesByDate(LocalDate date) {
        return factureDAO.findByDate(date);
    }
    
    /**
     * Marque une facture comme payée
     */
    public void payFacture(int factureId) {
        Facture facture = factureDAO.findById(factureId);
        if (facture != null) {
            facture.setStatut("PAYEE");
            factureDAO.update(facture);
            System.out.println("✓ Facture marquée comme payée");
        }
    }
    
    /**
     * Calcule le total des revenus
     */
    public double getTotalRevenue() {
        return factureDAO.calculateTotalRevenue();
    }
    
    /**
     * Calcule le montant en attente
     */
    public double getPendingAmount() {
        return factureDAO.calculatePendingAmount();
    }
    
    /**
     * Compte les factures payées
     */
    public int countFacturesPayees() {
        return factureDAO.countFacturesPayees();
    }
}

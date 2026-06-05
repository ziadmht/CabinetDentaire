package dao.impl;

import model.Facture;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DAO pour gérer les Factures
 * Hérite d'AbstractDAO
 */
public class FactureDAO extends AbstractDAO<Facture> {
    
    /**
     * Recherche les factures d'un patient
     */
    public List<Facture> findByPatientId(int patientId) {
        return getStorage().values().stream()
                .filter(f -> f.getPatientId() == patientId)
                .collect(Collectors.toList());
    }
    
    /**
     * Recherche les factures payées
     */
    public List<Facture> findFacturesPayees() {
        return getStorage().values().stream()
                .filter(f -> f.getStatut().equals("PAYEE"))
                .collect(Collectors.toList());
    }
    
    /**
     * Recherche les factures en attente de paiement
     */
    public List<Facture> findFacturesEnAttente() {
        return getStorage().values().stream()
                .filter(f -> f.getStatut().equals("EN_ATTENTE"))
                .collect(Collectors.toList());
    }
    
    /**
     * Recherche les factures d'une date donnée
     */
    public List<Facture> findByDate(LocalDate date) {
        return getStorage().values().stream()
                .filter(f -> f.getDateFacture().equals(date))
                .collect(Collectors.toList());
    }
    
    /**
     * Calcule le montant total des factures payées
     */
    public double calculateTotalRevenue() {
        return findFacturesPayees().stream()
                .mapToDouble(Facture::getMontantTotal)
                .sum();
    }
    
    /**
     * Calcule le montant total des factures en attente
     */
    public double calculatePendingAmount() {
        return findFacturesEnAttente().stream()
                .mapToDouble(Facture::getMontantTotal)
                .sum();
    }
    
    /**
     * Compte les factures payées
     */
    public int countFacturesPayees() {
        return findFacturesPayees().size();
    }
}

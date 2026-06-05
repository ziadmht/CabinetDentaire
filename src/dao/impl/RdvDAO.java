package dao.impl;

import model.Rdv;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DAO pour gérer les Rendez-vous
 * Hérite d'AbstractDAO
 */
public class RdvDAO extends AbstractDAO<Rdv> {
    
    /**
     * Recherche les RDV d'un patient
     */
    public List<Rdv> findByPatientId(int patientId) {
        return getStorage().values().stream()
                .filter(r -> r.getPatientId() == patientId)
                .collect(Collectors.toList());
    }
    
    /**
     * Recherche les RDV d'un médecin
     */
    public List<Rdv> findByMedecinId(int medecinId) {
        return getStorage().values().stream()
                .filter(r -> r.getMedecinId() == medecinId)
                .collect(Collectors.toList());
    }
    
    /**
     * Recherche les RDV du jour
     */
    public List<Rdv> findRdvOfToday() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfDay = now.toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = now.toLocalDate().atTime(23, 59, 59);
        
        return getStorage().values().stream()
                .filter(r -> r.getDateRdv().isAfter(startOfDay) && r.getDateRdv().isBefore(endOfDay))
                .collect(Collectors.toList());
    }
    
    /**
     * Recherche les RDV en attente de confirmation
     */
    public List<Rdv> findRdvEnAttente() {
        return getStorage().values().stream()
                .filter(r -> r.getStatut().equals("EN_ATTENTE"))
                .collect(Collectors.toList());
    }
    
    /**
     * Recherche les RDV confirmés
     */
    public List<Rdv> findRdvConfirmes() {
        return getStorage().values().stream()
                .filter(r -> r.getStatut().equals("CONFIRME"))
                .collect(Collectors.toList());
    }
    
    /**
     * Compte les RDV du jour
     */
    public int countRdvToday() {
        return findRdvOfToday().size();
    }
}

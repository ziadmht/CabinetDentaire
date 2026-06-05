package dao.impl;

import model.Consultation;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DAO pour gérer les Consultations
 * Hérite d'AbstractDAO
 */
public class ConsultationDAO extends AbstractDAO<Consultation> {
    
    /**
     * Recherche les consultations d'un patient
     */
    public List<Consultation> findByPatientId(int patientId) {
        return getStorage().values().stream()
                .filter(c -> c.getPatientId() == patientId)
                .collect(Collectors.toList());
    }
    
    /**
     * Recherche les consultations d'un médecin
     */
    public List<Consultation> findByMedecinId(int medecinId) {
        return getStorage().values().stream()
                .filter(c -> c.getMedecinId() == medecinId)
                .collect(Collectors.toList());
    }
    
    /**
     * Recherche les consultations d'une date donnée
     */
    public List<Consultation> findByDate(LocalDate date) {
        return getStorage().values().stream()
                .filter(c -> c.getDateConsultation().toLocalDate().equals(date))
                .collect(Collectors.toList());
    }
    
    /**
     * Recherche les consultations avec diagnostic
     */
    public List<Consultation> findWithDiagnosis() {
        return getStorage().values().stream()
                .filter(c -> c.getDiagnostic() != null && !c.getDiagnostic().isEmpty())
                .collect(Collectors.toList());
    }
    
    /**
     * Compte les consultations du patient
     */
    public int countConsultationsByPatient(int patientId) {
        return findByPatientId(patientId).size();
    }
}

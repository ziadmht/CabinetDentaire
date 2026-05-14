package dao.impl;

import model.Consultation;
import java.util.List;
import java.util.stream.Collectors;

public class ConsultationDAO extends AbstractDAO<Consultation> {

    public List<Consultation> findByDossierId(int dossierId) {
        return storage.values().stream()
                .filter(c -> c.getDossierMedical() != null && c.getDossierMedical().getId() == dossierId)
                .collect(Collectors.toList());
    }

    public List<Consultation> findByStatut(String statut) {
        return storage.values().stream()
                .filter(c -> statut.equalsIgnoreCase(c.getStatut()))
                .collect(Collectors.toList());
    }
}

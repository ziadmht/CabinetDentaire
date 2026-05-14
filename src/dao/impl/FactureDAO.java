package dao.impl;

import model.Facture;
import java.util.List;
import java.util.stream.Collectors;

public class FactureDAO extends AbstractDAO<Facture> {

    public List<Facture> findByStatut(String statut) {
        return storage.values().stream()
                .filter(f -> statut.equalsIgnoreCase(f.getStatut()))
                .collect(Collectors.toList());
    }

    public List<Facture> findByConsultationId(int consultationId) {
        return storage.values().stream()
                .filter(f -> f.getConsultation() != null && f.getConsultation().getId() == consultationId)
                .collect(Collectors.toList());
    }
}

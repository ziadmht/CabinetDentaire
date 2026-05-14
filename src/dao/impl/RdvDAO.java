package dao.impl;

import model.Rdv;
import java.util.List;
import java.util.stream.Collectors;

public class RdvDAO extends AbstractDAO<Rdv> {

    public List<Rdv> findByPatientId(int patientId) {
        return storage.values().stream()
                .filter(r -> r.getPatient() != null && r.getPatient().getId() == patientId)
                .collect(Collectors.toList());
    }

    public List<Rdv> findByMedecinId(int medecinId) {
        return storage.values().stream()
                .filter(r -> r.getMedecin() != null && r.getMedecin().getId() == medecinId)
                .collect(Collectors.toList());
    }

    public List<Rdv> findByStatut(String statut) {
        return storage.values().stream()
                .filter(r -> statut.equalsIgnoreCase(r.getStatut()))
                .collect(Collectors.toList());
    }
}

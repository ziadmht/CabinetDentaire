package dao.impl;

import model.DossierMedical;
import java.util.Optional;

public class DossierMedicalDAO extends AbstractDAO<DossierMedical> {

    public Optional<DossierMedical> findByPatientId(int patientId) {
        return getStorage().values().stream()
                .filter(d -> d.getPatient() != null && d.getPatient().getId() == patientId)
                .findFirst();
    }
}

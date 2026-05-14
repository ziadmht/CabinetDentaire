package dao.impl;

import model.Patient;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PatientDAO extends AbstractDAO<Patient> {

    public Optional<Patient> findByEmail(String email) {
        return storage.values().stream()
                .filter(p -> email.equals(p.getEmail()))
                .findFirst();
    }

    public List<Patient> findByNom(String nom) {
        return storage.values().stream()
                .filter(p -> p.getNom().toLowerCase().contains(nom.toLowerCase()))
                .collect(Collectors.toList());
    }
}

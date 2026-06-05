package dao.impl;

import model.Medecin;
import java.util.List;
import java.util.stream.Collectors;

public class MedecinDAO extends AbstractDAO<Medecin> {

    public List<Medecin> findBySpecialite(String specialite) {
        return getStorage().values().stream()
                .filter(m -> specialite.equalsIgnoreCase(m.getSpecialite()))
                .collect(Collectors.toList());
    }
}

package dao.impl;

import dao.GenericDAO;
import model.BaseEntity;
import java.util.*;

/**
 * Classe abstraite pour l'implémentation DAO
 * Utilise HashMap pour le stockage en mémoire (préparation pour JDBC)
 */
public abstract class AbstractDAO<T extends BaseEntity> implements GenericDAO<T> {
    protected Map<Integer, T> storage = new HashMap<>();
    protected int nextId = 1;
    
    @Override
    public void save(T entity) {
        if (entity.getId() == 0) {
            entity.setId(nextId++);
        }
        storage.put(entity.getId(), entity);
        System.out.println("✓ Entité sauvegardée: " + entity.getId());
    }
    
    @Override
    public void update(T entity) {
        if (storage.containsKey(entity.getId())) {
            storage.put(entity.getId(), entity);
            System.out.println("✓ Entité mise à jour: " + entity.getId());
        } else {
            System.out.println("✗ Entité non trouvée: " + entity.getId());
        }
    }
    
    @Override
    public void delete(int id) {
        if (storage.remove(id) != null) {
            System.out.println("✓ Entité supprimée: " + id);
        } else {
            System.out.println("✗ Entité non trouvée: " + id);
        }
    }
    
    @Override
    public T findById(int id) {
        return storage.get(id);
    }
    
    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }
    
    public int getTotalCount() {
        return storage.size();
    }
}

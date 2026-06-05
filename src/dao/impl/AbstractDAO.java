package dao.impl;

import dao.GenericDAO;
import model.BaseEntity;
import java.util.*;

/**
 * Classe abstraite pour l'implémentation DAO
 * Utilise un stockage STATIC pour simuler une base de données partagée en mémoire
 */
public abstract class AbstractDAO<T extends BaseEntity> implements GenericDAO<T> {
    // Simulation d'une base de données centrale partagée entre toutes les instances
    private static final Map<Class<?>, Map<Integer, Object>> globalStorage = new HashMap<>();
    private static final Map<Class<?>, Integer> nextIds = new HashMap<>();

    @SuppressWarnings("unchecked")
    protected Map<Integer, T> getStorage() {
        // Correction du cast générique
        return (Map<Integer, T>) (Map<?, ?>) globalStorage.computeIfAbsent(this.getClass(), k -> new HashMap<Integer, Object>());
    }

    protected int getNextId() {
        int id = nextIds.getOrDefault(this.getClass(), 1);
        nextIds.put(this.getClass(), id + 1);
        return id;
    }
    
    @Override
    public void save(T entity) {
        if (entity.getId() == 0) {
            entity.setId(getNextId());
        }
        getStorage().put(entity.getId(), entity);
    }
    
    @Override
    public void update(T entity) {
        if (getStorage().containsKey(entity.getId())) {
            getStorage().put(entity.getId(), entity);
        }
    }
    
    @Override
    public void delete(int id) {
        getStorage().remove(id);
    }
    
    @Override
    public T findById(int id) {
        return getStorage().get(id);
    }
    
    @Override
    public List<T> findAll() {
        return new ArrayList<>(getStorage().values());
    }
}

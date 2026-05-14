package dao.impl;

import dao.GenericDAO;
import model.BaseEntity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class AbstractDAO<T extends BaseEntity> implements GenericDAO<T> {

    protected final Map<Integer, T> storage = new HashMap<>();

    @Override
    public void create(T entity) {
        storage.put(entity.getId(), entity);
    }

    @Override
    public Optional<T> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void update(T entity) {
        storage.put(entity.getId(), entity);
    }

    @Override
    public void delete(int id) {
        storage.remove(id);
    }
}

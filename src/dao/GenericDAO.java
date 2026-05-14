package dao;

import model.BaseEntity;
import java.util.List;
import java.util.Optional;

public interface GenericDAO<T extends BaseEntity> {
    void create(T entity);
    Optional<T> findById(int id);
    List<T> findAll();
    void update(T entity);
    void delete(int id);
}

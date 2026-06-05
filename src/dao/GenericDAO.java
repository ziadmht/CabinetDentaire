package dao;

import model.BaseEntity;
import java.util.List;

/**
 * Interface générique CRUD pour tous les DAOs
 * Respecte le pattern DAO
 */
public interface GenericDAO<T extends BaseEntity> {
    void save(T entity);
    void update(T entity);
    void delete(int id);
    T findById(int id);
    List<T> findAll();
}

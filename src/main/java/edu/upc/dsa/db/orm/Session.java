package edu.upc.dsa.db.orm;

import java.util.HashMap;
import java.util.List;

public interface Session {
    void save(Object entity);
    void close();
    Object get(Class<?> theClass, Object ID);
    void update(Object object);
    void delete(Object object);
    <T> List<T> findAll(Class<T> theClass);
    <T> List<T> findAll(Class<T> theClass, HashMap<String, Object> params);
    <T> List<T> query(String query, Class<T> theClass, HashMap<String, Object> params);
}
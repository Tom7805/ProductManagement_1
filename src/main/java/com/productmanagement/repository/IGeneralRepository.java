package com.productmanagement.repository;

import java.util.List;
import java.util.Map;

public interface IGeneralRepository<T> {
    void add(String id, T item);
    void update(String id, T item);
    void delete(String id);
    T findById(String id);
    List<T> findAll();
    Map<String, T> getDataStore();
    void setDataStore(Map<String, T> dataStore);
}
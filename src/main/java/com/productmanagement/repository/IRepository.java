package com.productmanagement.repository;

import java.util.List;
import java.util.Map;

public interface IRepository<T> {
    void add(String id, T item);
    T findById(String id);
    List<T> findAll();
    void delete(String id);
    Map<String, T> getDataStore();
    void setDataStore(Map<String, T> data);
}
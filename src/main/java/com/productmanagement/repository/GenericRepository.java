package com.productmanagement.repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GenericRepository<T> implements IGeneralRepository<T> {
    private Map<String, T> dataStore = new LinkedHashMap<>();

    @Override
    public void add(String id, T item) {
        dataStore.put(id, item);
    }

    @Override
    public void update(String id, T item) {
        dataStore.put(id, item);
    }

    @Override
    public void delete(String id) {
        dataStore.remove(id);
    }

    @Override
    public T findById(String id) {
        return dataStore.get(id);
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(dataStore.values());
    }

    @Override
    public Map<String, T> getDataStore() {
        return dataStore;
    }

    @Override
    public void setDataStore(Map<String, T> dataStore) {
        if (dataStore != null) {
            this.dataStore = dataStore;
        }
    }
}
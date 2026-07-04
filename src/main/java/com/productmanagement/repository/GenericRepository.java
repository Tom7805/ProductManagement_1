package com.productmanagement.repository;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GenericRepository<T> implements IRepository<T> {
    private Map<String, T> dataStore = new LinkedHashMap<>;
}

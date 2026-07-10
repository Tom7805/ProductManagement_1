package com.productmanagement.repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GenericRepository<T> implements IRepository<T> {
    private Map<String, T> dataStore = new LinkedHashMap<>();

    @Override
    public void add(String id, T item) { dataStore.put(id, item); }

    @Override
    public T findById(String id) { return dataStore.get(id); }

    @Override
    public List<T> findAll() { return new ArrayList<>(dataStore.values()); }

    @Override
    public void delete(String id) { dataStore.remove(id); }

    @Override
    public Map<String, T> getDataStore() { return dataStore; }

    @Override
    public void setDataStore(Map<String, T> data) { if (data != null) this.dataStore = data; }
}

//Tạo một bảng (Map) có tên là dataStore
//Dùng LinkedHashMap để các sản phẩm thêm trước đứng trước, thêm sau sẽ ở sau(có thể lưu nhiều đối tượng)
//String là kiểu dữ liệu của Key
//T là kiểu dữ liệu của Value
//Map là một interface, nó định nghĩa rằng bất kỳ class nào triển khai nó đều phải có các phương thức như: V put(K key, V value);, V get(Object key);, V remove(Object key);
//LinkedHashMap là class implements interface Map(biến dataStore có kiểu Map, nhưng đôi tượng thật bên trong là LinkedHashMap)
/**
 *dataStore
 *      │
 *      ▼
 * Map<String, T>
 *      │
 *      ▼
 * ┌───────────────────────────────┐
 * │ LinkedHashMap<String, T>      │
 * │                               │
 * │ "P01" → Product(...)          │
 * │ "P02" → Product(...)          │
 * │ "P03" → Product(...)          │
 * └───────────────────────────────┘
 */

/**
 * Nếu T là Product thì Map<String, Product> tức "P01"-------->Product
 * id: một chuỗi(String)
 * item: một đối ượng có kiểu T (item là một biến tham chiếu của đối tượng T)
 * Giả sử tạo một đối tượng Product p1 = new Product("P01", "Laptop", 30000);
 * chạy hàm repo.add("P01", p1); : tức là p1 ở đây là item và p1 này là một đối tượng của kiểu Product. (Thì Map sẽ chưas [Key]"P01"  -----------> [Value]Product("P01","Laptop",30000000)
 * T -> Product (kiểu dữ liệu)
 * p1 -> Product(...) (đối tượng)
 * item -> p1 ->Product("P01", "Laptop", 30000)
 *
 *
 * Ví dụ trực quan:
 * Product p = new Product("P01","Laptop",30000000);
 * dataStore.put("P01", p);
 * thì Map sẽ chứa:
 * Key                     Value
 * -----------------------------------------------
 * "P01"  ------------->   p
 *                          │
 *                          ▼
 *               new Product("P01","Laptop",30000000)
 * ->tức p là đối tượng đại diện có kiểu Product
 *
 */
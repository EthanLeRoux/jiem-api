package com.enlr.jiemapi.repositories;

import com.enlr.jiemapi.util.query.SortDirection;
import com.google.cloud.firestore.Query;

import java.util.ArrayList;
import java.util.List;

public interface IRepository<T, ID> {
    T save(T entity);
    T findById(ID id);
    T update(T entity);
    void delete(T entity);
    ArrayList<T> findAllBy(String fieldName, Object value, String orderByField, SortDirection orderDirection, int limit);
}

package com.enlr.jiemapi.repositories;

import com.google.cloud.firestore.Query;

import java.util.ArrayList;
import java.util.List;

public interface IRepository<T, ID> {
    T save(T entity);
    T findById(ID id);
    void delete(T entity);
    Iterable<T> findAll();
    ArrayList<T> findAllBy(String fieldName, String value, String orderByField, Query.Direction orderDirection, int limit);
}

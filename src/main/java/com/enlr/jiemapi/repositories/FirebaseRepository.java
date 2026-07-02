package com.enlr.jiemapi.repositories;

import com.enlr.jiemapi.models.ModelEntity;
import com.enlr.jiemapi.util.query.SortDirection;
import com.google.cloud.firestore.*;

import java.util.ArrayList;

public class FirebaseRepository<T extends ModelEntity<T>> implements IRepository<T, String> {

    private final Firestore db;
    private final Class<T> entityClass;
    private final String collectionName;

    public FirebaseRepository(Firestore firestore, Class<T> entityClass, String collectionName) {
        this.db = firestore;
        this.entityClass = entityClass;
        this.collectionName = collectionName;
    }

    @Override
    public T save(T entity) {
        try {
            DocumentReference docRef = db.collection(collectionName).add(entity).get();
            entity.setId(docRef.getId());
            return entity;
        } catch (Exception e) {
            System.out.println("Error saving entity: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public T findById(String id) {
        try {
            DocumentReference docRef = db.collection(collectionName).document(id);
            DocumentSnapshot document = docRef.get().get();

            if (document.exists()) {
                T entity = document.toObject(entityClass);
                if (entity != null) {
                    entity.setId(document.getId());
                }
                return entity;
            }
            return null;
        } catch (Exception e) {
            System.out.println("Error finding entity by ID: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public T update(T entity) {
        try {
            DocumentReference docRef = db.collection(collectionName).document(entity.getId());
            docRef.set(entity).get();
            return entity;
        } catch (Exception e) {
            System.out.println("Error updating entity: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(T entity) {
        try {
            db.collection(collectionName).document(entity.getId()).delete().get();
            System.out.println("Entity deleted successfully.");
        } catch (Exception e) {
            System.out.println("Error deleting entity: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public ArrayList<T> findAllBy(String fieldName, Object value, String orderByField, SortDirection orderDirection, int limit) {
        CollectionReference collRef = db.collection(collectionName);
        Query query = collRef.whereEqualTo(fieldName, value);
        ArrayList<T> entities = new ArrayList<>();

        try {
            if (orderByField != null && orderDirection != null) {
                Query.Direction firestoreDirection = (orderDirection == SortDirection.ASC)
                        ? Query.Direction.ASCENDING
                        : Query.Direction.DESCENDING;
                query = query.orderBy(orderByField, firestoreDirection);
            }

            if (limit > 0) {
                query = query.limit(limit);
            }

            QuerySnapshot querySnapshot = query.get().get();

            for (DocumentSnapshot document : querySnapshot.getDocuments()) {
                T entity = document.toObject(entityClass);
                if (entity != null) {
                    entity.setId(document.getId());
                    entities.add(entity);
                }
            }
            return entities;
        } catch (Exception e) {
            System.out.println("Error finding entities by field: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public boolean existsById(String id){
        try {
            DocumentReference docRef = db.collection(collectionName).document(id);
            if(docRef.get().get().exists()) {
                return true;
            }
        } catch (Exception e) {
            System.out.println("Error checking if entity exists by ID: " + e.getMessage());
        }
        return false;
    }
}
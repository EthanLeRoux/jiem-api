package com.enlr.jiemapi.repositories;

import com.enlr.jiemapi.models.ModelEntity;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.cloud.FirestoreClient;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class FirebaseRepository<T> implements IRepository<ModelEntity, String> {

    private final Firestore db;
    private final Class<ModelEntity> entityClass;
    private final String collectionName;

    public FirebaseRepository(Firestore firestore, Class<ModelEntity> entityClass, String collectionName) {
        this.db = firestore;
        this.entityClass = entityClass;
        this.collectionName = collectionName;
    }

    @Override
    public ModelEntity save(ModelEntity entity) {
        try{
            DocumentReference docRef = db.collection(collectionName).add(entity).get();
            entity.setId(docRef.getId());
            return entity;
        }
        catch (Exception e) {
            System.out.println("Error saving entity: " + e.getMessage());
        }
        return null;
    }

    @Override
    public ModelEntity findById(String s) {
        try{
            DocumentReference docRef = db.collection(collectionName).document(s);
            ApiFuture<DocumentSnapshot> future = docRef.get();
            return future.get().toObject(entityClass);
        }
        catch (Exception e) {
            System.out.println("Error finding entity by ID: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void delete(ModelEntity entity) {
        try{
            db.collection(collectionName).document(entity.getId()).delete().get();
            System.out.println("Entity deleted successfully.");
        }
        catch (Exception e) {
            System.out.println("Error deleting entity: " + e.getMessage());
        }
    }

    @Override
    public Iterable<ModelEntity> findAll() {
        return null;
    }

    public ArrayList<ModelEntity> findAllBy(String fieldName, String value,String orderByField, Query.Direction orderDirection, int limit) {
        CollectionReference collRef = db.collection(collectionName);
        Query query = collRef.whereEqualTo(fieldName, value);
        ArrayList<ModelEntity> entities = new ArrayList<>();

        try{
            ApiFuture<QuerySnapshot> querySnapshot = query.orderBy(orderByField, orderDirection).limit(limit).get();

            for (DocumentSnapshot document : querySnapshot.get().getDocuments()) {
                ModelEntity entity = document.toObject(entityClass);
                entities.add(entity);
            }
            return entities;
        }
        catch (Exception e) {
            System.out.println("Error finding entities by field: " + e.getMessage());
        }
        return entities;
    }
}
package com.enlr.jiemapi.util.firebase;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.FileInputStream;
import java.io.IOException;

import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;

@Configuration
public class FirebaseConfig {

    // Inject the path from your application.properties
    @Value("${firebase.config.path}")
    private String pathToJiemServAccKey;

    @Bean
    public Firestore firestoreDb() {
        try (FileInputStream serviceAccount = new FileInputStream(pathToJiemServAccKey)) {
            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            FirebaseApp app = FirebaseApp.initializeApp(options);
            Firestore db = FirestoreClient.getFirestore();

            System.out.println("Firebase Firestore database initialized successfully as a Spring Bean.");
            return db;
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize Firebase: " + e.getMessage(), e);
        }
    }
}
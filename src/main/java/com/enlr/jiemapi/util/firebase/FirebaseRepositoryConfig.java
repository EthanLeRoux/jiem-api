package com.enlr.jiemapi.util.firebase;

import com.enlr.jiemapi.models.EmailLog;
import com.enlr.jiemapi.models.User;
import com.enlr.jiemapi.repositories.FirebaseRepository;
import com.google.cloud.firestore.Firestore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FirebaseRepositoryConfig {

    private final Firestore firestore;

    // Spring provides the Firestore bean here
    public FirebaseRepositoryConfig(Firestore firestore) {
        this.firestore = firestore;
    }

    @Bean
    public FirebaseRepository<User> userRepository() {
        return new FirebaseRepository<>(firestore, User.class, "users");
    }

    @Bean
    public FirebaseRepository<EmailLog> emailLogRepository() {
        return new FirebaseRepository<>(firestore, EmailLog.class, "emaillogs");
    }
}
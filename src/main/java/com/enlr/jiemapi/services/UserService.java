package com.enlr.jiemapi.services;

import com.enlr.jiemapi.models.User;
import com.enlr.jiemapi.repositories.FirebaseRepository;
import com.enlr.jiemapi.util.query.SortDirection;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

@Service
public class UserService {

    private final FirebaseRepository<User> userRepository;

    public UserService(FirebaseRepository<User> userRepository) {
        this.userRepository = userRepository;
    }

    public User registerNewUser(User user) {
        // Business logic here (e.g., password hashing, validation)
        return userRepository.save(user);
    }
}
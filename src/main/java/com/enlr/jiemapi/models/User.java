package com.enlr.jiemapi.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User extends ModelEntity<User> {
    private String username;
    private String email;
    private String password;

    public User() {
    }

    public User(String name, String email, String password) {
        this.username = name;
        this.email = email;
        this.password = password;
    }
}

package com.assignment10.solid;

public class InMemoryUserRepository implements UserRepository {

    @Override
    public void save(String name, String email) {
        System.out.println("User saved in database: " + name);
    }
}

package com.anishKumar.learnSpringBoot;

public class Postgres implements DataBase{
    @Override
    public void save(String user) {
        System.out.println("postgres is saving user");
    }
}

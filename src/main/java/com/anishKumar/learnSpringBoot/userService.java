package com.anishKumar.learnSpringBoot;

public class userService {
    DataBase db;
    public userService(DataBase dataBase){
        this.db=dataBase;
    }
    public void saveUser(String user){
        System.out.println("UserSever is saving user");
        db.save(user);

    }

}

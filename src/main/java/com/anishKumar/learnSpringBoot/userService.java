package com.anishKumar.learnSpringBoot;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class userService {
    DataBase db;
     Configurations configurations;
    public userService( DataBase dataBase , Configurations configurations){
        this.db=dataBase;
        this.configurations=configurations;
    }
    public void saveUser(String user){
        System.out.println("UserSever is saving user "+user+"with property"+configurations.getType());
        db.save(user);

    }

}

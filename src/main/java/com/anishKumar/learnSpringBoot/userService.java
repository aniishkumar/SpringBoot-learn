package com.anishKumar.learnSpringBoot;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class userService {
    DataBase db;
    public userService( DataBase dataBase){
        this.db=dataBase;
    }
    public void saveUser(String user){
        System.out.println("UserSever is saving user "+user);
        db.save(user);

    }

}

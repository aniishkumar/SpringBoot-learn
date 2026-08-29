package com.anishKumar.learnSpringBoot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component("mysql")
@ConditionalOnProperty(name="db.type",havingValue="mysql")
public class mySqlDatabase implements DataBase{
    @Override
    public void save(String user){
        System.out.println("MySQLDatabase is saving user");
    }

}

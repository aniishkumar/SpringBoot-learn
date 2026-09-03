package com.anishKumar.learnSpringBoot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component("postgres")
@ConditionalOnProperty(name="db.type",havingValue="postgres")
public class Postgres implements DataBase{
    @Override
    public void save(String user) {
        System.out.println("postgres is saving user");
    }
}

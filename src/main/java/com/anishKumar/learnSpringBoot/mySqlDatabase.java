package com.anishKumar.learnSpringBoot;

public class mySqlDatabase implements DataBase{
    @Override
    public void save(String user){
        System.out.println("MySQLDatabase is saving user");
    }

}

package com.anishKumar.learnSpringBoot.Controller;

import java.math.BigDecimal;
import java.util.Optional;

public class LinkedInJOB {
    public static void main(String args[]){

        BigDecimal money = new BigDecimal("123");
        System.out.println(money.multiply(new BigDecimal(32)));

        Optional<String> offer = checkJobOffer("anish");
        System.out.println(offer.orElse("no job"));
    }

    static Optional<String> checkJobOffer(String name){
        if(name.startsWith("ani")){
            return Optional.of("job offered granted");
        }
        else{
            return Optional.empty();
        }
    }
}

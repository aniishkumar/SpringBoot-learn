package com.anishKumar.learnSpringBoot.Controller;

import java.util.Optional;

public class LinkedInJOB {
    public static void main(String args[]){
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

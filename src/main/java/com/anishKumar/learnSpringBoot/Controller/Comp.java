package com.anishKumar.learnSpringBoot.Controller;

import java.util.*;

record MovieTitle(String name, double rating , int releaseYear){}

public class Comp {
    public static void main(String args[]){
        List<MovieTitle> title = new ArrayList<>();
        title.add(new MovieTitle("dume" , 435,2022));
        title.add(new MovieTitle("spiderMan",4343,2012));
        title.sort(Comparator.comparingDouble(MovieTitle::rating).reversed());
        System.out.println(title);

    }

}

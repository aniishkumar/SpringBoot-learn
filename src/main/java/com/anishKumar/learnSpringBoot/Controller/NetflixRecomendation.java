package com.anishKumar.learnSpringBoot.Controller;
import java.util.*;
record NetflixTitle(String name,String genre, double rating ,double runtime){}
public class NetflixRecomendation {


    public static void main(String[] args) {
        List<NetflixTitle> catelog = List.of(new NetflixTitle("spider-man", "action", 9, 4.2), new NetflixTitle("inception","comedy",6,32));
        Set<String> movieNightGenre = Set.of("action", "Sci-fi");
        List<NetflixTitle> list= catelog.stream().filter(movie-> movieNightGenre.contains(movie.genre()))
                .filter(movie -> movie.rating()>6).sorted(Comparator.comparingDouble(NetflixTitle::rating).reversed()).limit(3)
                .toList();



        System.out.println(list.toString());
    }
}

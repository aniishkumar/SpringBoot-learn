package com.anishKumar.learnSpringBoot.Controller;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class date {
    public static void main(String[] args){
        LocalDate finalMatchDate = LocalDate.of(2026,8,4);
        LocalDate today = LocalDate.of(2026,7,16);

        Period daysUntillFinal = Period.between(today,finalMatchDate);
        System.out.println(daysUntillFinal);

        LocalDateTime kickoff=LocalDateTime.of(2026,7,2,3,14);
        LocalDateTime end=LocalDateTime.of(2026,7,2,4,14);

        Duration matchLength = Duration.between(kickoff,end);
        System.out.println(matchLength);


        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd MMMM yyy hh:mm:ss");
        System.out.println(kickoff.format(format));

    }

}

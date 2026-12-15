package com.anishKumar.learnSpringBoot.Controller;

class InvalidTicketException extends RuntimeException{
    InvalidTicketException(String message){
        super(message);
    }
}

class MovieSecurity{
     void enterTheater(String ticketCode,String screen,String seatNo) throws InvalidTicketException{
        if(!ticketCode.startsWith("tkt")){
            throw new InvalidTicketException("Invalid ticket number"+ ticketCode);
        }
        System.out.println("Welcome");
    }

}
public class TheaterSecurity {
    public static void main(String args[]) {
        MovieSecurity movieSecurity = new MovieSecurity();
        try{
        movieSecurity.enterTheater("tt-123", "2", "4b");
        }
        catch (InvalidTicketException e){
            System.out.println(e.getMessage());
            System.out.println(e.getClass());
        }

    }
}

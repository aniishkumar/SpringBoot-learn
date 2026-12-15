package com.anishKumar.learnSpringBoot;

public class exceptionsLearn {
    public static void main(String args[]){
       try {
           String name = "anish";

           int n = Integer.parseInt(name);
       } catch (NumberFormatException e) {
           System.out.println("reason" + e.getMessage());
       }
       finally{
           System.out.println("aya");
       }
    }

}

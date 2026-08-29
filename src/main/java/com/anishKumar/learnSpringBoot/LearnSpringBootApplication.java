package com.anishKumar.learnSpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LearnSpringBootApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(LearnSpringBootApplication.class, args);
	}

	public LearnSpringBootApplication(userService userService){
		this.userService=userService;
	}
	userService userService;
	@Override
	public void run(String... args) throws Exception{
		userService.saveUser("anish is the user");
	}
}

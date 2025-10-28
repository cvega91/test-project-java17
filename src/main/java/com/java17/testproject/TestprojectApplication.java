package com.java17.testproject;

import com.java17.testproject.model.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

@SpringBootApplication
public class TestprojectApplication {

	public static void main(String[] args) {
		SpringApplication.run(TestprojectApplication.class, args);


		long startTime = System.nanoTime();

		List<User> users = new ArrayList<>();
        String[] names = {"John", "Jane", "Peter", "Mary", "Paul", "Emma", "James", "Olivia", "Robert", "Sophia"};
        String[] genders = {"Male", "Female"};
        Random random = new Random();

        for (int i = 0; i < 50; i++) {
            String name = names[random.nextInt(names.length)];
            int age = random.nextInt(53) + 18; // 18 to 70
            long minDay = LocalDate.of(1954, 1, 1).toEpochDay();
            long maxDay = LocalDate.of(2006, 12, 31).toEpochDay();
            long randomDay = ThreadLocalRandom.current().nextLong(minDay, maxDay);
            LocalDate dateOfBirth = LocalDate.ofEpochDay(randomDay);
            String gender = genders[random.nextInt(genders.length)];
            users.add(new User(name, age, dateOfBirth, gender));
        }

        // You can now use the 'users' list
        // For example, print them out:
        for (User user : users) {
            System.out.println("User: " + user.getName() + ", Age: " + user.getAge() + ", DoB: " + user.getDateOfBirth() + ", Gender: " + user.getGender());
        }
		long endTime = System.nanoTime();

		System.out.println("Time elapsed: " + (endTime - startTime)+ " nanosegundo");
		System.out.println("Time elapsed: " + (endTime - startTime)/1000 + " microsegundos");
		System.out.println("Time elapsed: " + (endTime - startTime)/1000000 + " milisegundos");
		System.out.println("Time elapsed: " + (endTime - startTime)/1000000000 + " segundos");
	}

}

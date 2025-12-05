package com.cafefinder.app.config;

import com.cafefinder.app.model.Cafe;
import com.cafefinder.app.model.User;
import com.cafefinder.app.repo.CafeRepo;
import com.cafefinder.app.repo.UserRepo;
import com.cafefinder.app.repo.ReviewRepo;
import com.cafefinder.app.repo.BusyRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.*;

@Configuration
public class SeedData {
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    CommandLineRunner init(CafeRepo cafes, UserRepo users, ReviewRepo reviews, BusyRepo busyRepo, PasswordEncoder encoder){
        return args -> {
            // Create sample users if none exist
            if(users.count() == 0){
                List<User> sampleUsers = SeedDataHelper.createSampleUsers(encoder);
                for (User user : sampleUsers) {
                    users.save(user);
                }
                System.out.println("Created " + sampleUsers.size() + " sample users");
            } else {
                // Ensure admin accounts exist even if users already exist
                List<User> adminUsers = SeedDataHelper.createAdminUsers(encoder);
                int createdCount = 0;
                for (User admin : adminUsers) {
                    // Use existsByUsername to avoid issues with duplicate usernames
                    if (!users.existsByUsername(admin.getUsername())) {
                        users.save(admin);
                        createdCount++;
                        System.out.println("Created admin account: " + admin.getUsername());
                    }
                }
                if (createdCount > 0) {
                    System.out.println("Created " + createdCount + " additional admin accounts");
                }
            }

            // Create sample cafes - only use static data from database
            // Google Places API is no longer used to fetch new cafes
            if(cafes.count() == 0){
                System.out.println("Database is empty, creating static sample cafes...");
                List<Cafe> sampleCafes = SeedDataHelper.createSampleCafes();
                for (Cafe cafe : sampleCafes) {
                    cafes.save(cafe);
                }
                System.out.println("Created " + sampleCafes.size() + " static sample cafes");
            } else {
                // Update existing cafes with correct hours (including Sunday)
                System.out.println("Updating hours for existing cafes to include Sunday...");
                for (Cafe cafe : cafes.findAll()) {
                    Map<Integer, String> hours = new HashMap<>();
                    for (int i = 0; i <= 6; i++) {  // 0=Sunday through 6=Saturday
                        hours.put(i, "7:00-19:00");
                    }
                    cafe.setHours(hours);
                    cafes.save(cafe);
                }
                System.out.println("Updated hours for all cafes");
            }
        };
    }
}

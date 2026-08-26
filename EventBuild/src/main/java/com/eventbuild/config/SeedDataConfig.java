package com.eventbuild.config;

import com.eventbuild.entity.Role;
import com.eventbuild.entity.User;
import com.eventbuild.entity.Venue;
import com.eventbuild.repository.UserRepository;
import com.eventbuild.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@RequiredArgsConstructor
public class SeedDataConfig implements CommandLineRunner {
    private final UserRepository userRepository;
    private final VenueRepository venueRepository;

    @Value("${app.seed-data.enabled:false}")
    private boolean seedDataEnabled;

    @Override
    public void run(String... args) throws Exception {
        if (seedDataEnabled && userRepository.count() == 0) {
            User organizer = new User();
            organizer.setName("Sarah Jenkins");
            organizer.setEmail("sarah.j@gmail.com");
            organizer.setRole(Role.ORGANIZER);
            userRepository.save(organizer);

            User user = new User();
            user.setName("David Smith");
            user.setEmail("dsmith88@yahoo.com");
            user.setRole(Role.USER);
            userRepository.save(user);

            Venue venue = new Venue();
            venue.setName("Downtown Community Center");
            venue.setAddress("450 Main St");
            venue.setCity("Chicago");
            venue.setCapacity(500);
            venueRepository.save(venue);
            
            System.out.println("=> Dev seed data loaded");
        }
    }
}

package lab308.lab308.model;

import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
public class Exposition extends Event {
    // Any Exposition-specific fields would go here

    public Exposition() {
        super();
    }

    public Exposition(LocalDate eventDate, Integer duration, String location, String title) {
        super(eventDate, duration, location, title);
    }
}


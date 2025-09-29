package lab308.lab308.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "event_type")

public class Event {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDate eventDate;

    private Integer duration;

    private String title;

    private String location;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL)
    private List <Guest> guestList = new ArrayList<>();


    public Event() {
    }

    public Event(LocalDate eventDate, Integer duration, String title, String location) {
        this.eventDate = eventDate;
        this.duration = duration;
        this.title = title;
        this.location = location;

    }


    public List<Guest> getGuestList() {
        return guestList;
    }

    public void setGuestList(List<Guest> guestList) {
        this.guestList = guestList;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }



    public void addGuest(Guest guest) {
        guestList.add(guest);
        guest.setEvent(this);
    }

    public void removeGuest(Guest guest) {
        guestList.remove(guest);
        guest.setEvent(null);
    }




}

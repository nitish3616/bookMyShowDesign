package model;

import java.util.List;

public class Screen {

private Long id;
private String name;
private List<Seat> seats;

public Screen(Long id,
              String name,
              List<Seat> seats) {
    
    this.id = id;
    this.name = name;
    this.seats = seats;
}

public List<Seat> getSeats() {
    return seats;
}

public String getName() {
    return name;
}
}
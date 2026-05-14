package model;


import java.time.LocalDateTime;

public class Show {

private Long id;
private Movie movie;
private Screen screen;
private Cinema cinema;
private LocalDateTime startTime;

public Show(Long id,
            Movie movie,
            Screen screen,
            Cinema cinema,
            LocalDateTime startTime) {
    
    this.id = id;
    this.movie = movie;
    this.screen = screen;
    this.cinema = cinema;
    this.startTime = startTime;
}

public Long getId() {
    return id;
}

public Movie getMovie() {
    return movie;
}

public Cinema getCinema() {
    return cinema;
}

public Screen getScreen() {
    return screen;
}
}

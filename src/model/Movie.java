package model;

public class Movie {

private Long id;
private String name;

public Movie(Long id,
             String name) {
    
    this.id = id;
    this.name = name;
}

public String getName() {
    return name;
}
}
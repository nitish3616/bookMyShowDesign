package model;

import java.util.List;

public class Cinema {

private Long id;
private String name;
private City city;
private List<Screen> screens;

public Cinema(Long id,
              String name,
              City city,
              List<Screen> screens) {
    
    this.id = id;
    this.name = name;
    this.city = city;
    this.screens = screens;
}

public String getName() {
    return name;
}

public City getCity() {
    return city;
}

public List<Screen> getScreens() {
    return screens;
}
}
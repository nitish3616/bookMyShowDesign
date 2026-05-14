package repository;

import model.Show;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ShowRepository {

private List<Show> shows =
        new ArrayList<>();

public void addShow(Show show) {
    
    shows.add(show);
}

public List<Show> getShowsByMovieAndCity(
        String movieName,
        String cityName
) {
    
    return shows.stream()
            .filter(show ->
                    show.getMovie()
                            .getName()
                            .equalsIgnoreCase(movieName)
                            
                            &&
                            
                            show.getCinema()
                                    .getCity()
                                    .getName()
                                    .equalsIgnoreCase(cityName)
            )
            .collect(Collectors.toList());
}
}
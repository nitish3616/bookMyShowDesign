package service;

import model.Show;
import repository.ShowRepository;

import java.util.List;

public class SearchService {

private ShowRepository showRepository;

public SearchService(
        ShowRepository showRepository
) {
    
    this.showRepository = showRepository;
}

public List<Show> searchShows(
        String movieName,
        String city
) {
    
    return showRepository
            .getShowsByMovieAndCity(
                    movieName,
                    city
            );
}
}
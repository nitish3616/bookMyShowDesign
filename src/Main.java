

import enums.SeatType;
import service.SeatLockService;
import model.*;
import service.PaymentService;
import repository.BookingRepository;
import repository.ShowRepository;
import service.BookingService;
import service.SearchService;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

public static void main(String[] args) {
    
    Scanner sc =
            new Scanner(System.in);
    
    ShowRepository showRepository =
            new ShowRepository();
    
    BookingRepository bookingRepository =
            new BookingRepository();
    
    SearchService searchService =
            new SearchService(showRepository);
    
    BookingService bookingService =
            new BookingService(
                    new SeatLockService(),
                    new PaymentService(),
                    bookingRepository
            );
    
    Map<Long, Show> showMap =
            new HashMap<>();
    
    Map<Long, List<ShowSeat>> showSeatMap =
            new HashMap<>();
    
    Long globalShowId = 1L;
    
    while (true) {
        
        System.out.println(
                "\n===== BOOK MY SHOW ====="
        );
        
        System.out.println("1. Create Cinema + Show");
        System.out.println("2. Search Shows");
        System.out.println("3. Book Tickets");
        System.out.println("4. Concurrent Booking Test");
        System.out.println("5. Exit");
        
        int choice =
                Integer.parseInt(sc.nextLine());
        
        switch (choice) {
            
            case 1:
                
                System.out.println(
                        "Enter City Name:"
                );
                
                String cityName =
                        sc.nextLine();
                
                City city =
                        new City(
                                1L,
                                cityName
                        );
                
                System.out.println(
                        "Enter Cinema Name:"
                );
                
                String cinemaName =
                        sc.nextLine();
                
                System.out.println(
                        "Enter Movie Name:"
                );
                
                String movieName =
                        sc.nextLine();
                
                Movie movie =
                        new Movie(
                                1L,
                                movieName
                        );
                
                System.out.println(
                        "Enter Number Of Screens:"
                );
                
                int totalScreens =
                        Integer.parseInt(
                                sc.nextLine()
                        );
                
                List<Screen> screens =
                        new ArrayList<>();
                
                Long seatId = 1L;
                
                for (int i = 1;
                     i <= totalScreens;
                     i++) {
                    
                    System.out.println(
                            "Enter Seat Count For Screen-"
                                    + i
                    );
                    
                    int seatCount =
                            Integer.parseInt(
                                    sc.nextLine()
                            );
                    
                    List<Seat> seats =
                            new ArrayList<>();
                    
                    for (int j = 1;
                         j <= seatCount;
                         j++) {
                        
                        Seat seat =
                                new Seat(
                                        seatId,
                                        "S" + j,
                                        SeatType.REGULAR
                                );
                        
                        seats.add(seat);
                        
                        seatId++;
                    }
                    
                    Screen screen =
                            new Screen(
                                    (long) i,
                                    "Screen-" + i,
                                    seats
                            );
                    
                    screens.add(screen);
                }
                
                Cinema cinema =
                        new Cinema(
                                1L,
                                cinemaName,
                                city,
                                screens
                        );
                
                for (Screen screen : screens) {
                    
                    Show show =
                            new Show(
                                    globalShowId,
                                    movie,
                                    screen,
                                    cinema,
                                    LocalDateTime.now()
                            );
                    
                    showRepository.addShow(show);
                    
                    showMap.put(
                            globalShowId,
                            show
                    );
                    
                    List<ShowSeat> showSeats =
                            new ArrayList<>();
                    
                    Long showSeatId = 1L;
                    
                    for (Seat seat
                            : screen.getSeats()) {
                        
                        ShowSeat showSeat =
                                new ShowSeat(
                                        showSeatId,
                                        show,
                                        seat,
                                        250
                                );
                        
                        showSeats.add(showSeat);
                        
                        showSeatId++;
                    }
                    
                    showSeatMap.put(
                            globalShowId,
                            showSeats
                    );
                    
                    globalShowId++;
                }
                
                System.out.println(
                        "Cinema And Shows Created"
                );
                
                break;
            
            case 2:
                
                System.out.println(
                        "Enter Movie Name:"
                );
                
                String searchMovie =
                        sc.nextLine();
                
                System.out.println(
                        "Enter City Name:"
                );
                
                String searchCity =
                        sc.nextLine();
                
                List<Show> shows =
                        searchService.searchShows(
                                searchMovie,
                                searchCity
                        );
                
                if (shows.isEmpty()) {
                    
                    System.out.println(
                            "No Shows Found"
                    );
                    
                } else {
                    
                    for (Show show : shows) {
                        
                        System.out.println(
                                "ShowId: "
                                        + show.getId()
                                        + " | Cinema: "
                                        + show.getCinema().getName()
                                        + " | Screen: "
                                        + show.getScreen().getName()
                        );
                    }
                }
                
                break;
            
            case 3:
                
                System.out.println(
                        "Enter Show Id:"
                );
                
                Long selectedShowId =
                        Long.parseLong(
                                sc.nextLine()
                        );
                
                List<ShowSeat> seats =
                        showSeatMap.get(
                                selectedShowId
                        );
                
                System.out.println(
                        "\nAvailable Seats"
                );
                
                for (ShowSeat seat : seats) {
                    
                    System.out.println(
                            seat.getSeat()
                                    .getSeatNumber()
                                    + " -> "
                                    + seat.getSeatStatus()
                    );
                }
                
                System.out.println(
                        "Enter Seat Numbers comma separated"
                );
                
                String inputSeats =
                        sc.nextLine();
                
                Set<String> requestedSeatNumbers =
                        Arrays.stream(
                                        inputSeats.split(",")
                                )
                                .map(String::trim)
                                .collect(Collectors.toSet());
                
                List<ShowSeat> requestedSeats =
                        seats.stream()
                                .filter(seat ->
                                        requestedSeatNumbers.contains(
                                                seat.getSeat()
                                                        .getSeatNumber()
                                        )
                                )
                                .collect(Collectors.toList());
                
                User user =
                        new User(
                                System.currentTimeMillis(),
                                "Nitish"
                        );
                
                try {
                    
                    bookingService.bookTickets(
                            user,
                            showMap.get(selectedShowId),
                            requestedSeats
                    );
                    
                    System.out.println(
                            "Booking Successful"
                    );
                    
                } catch (Exception e) {
                    
                    System.out.println(
                            "Booking Failed: "
                                    + e.getMessage()
                    );
                }
                
                break;
            
            case 4:

                    /*
                        CONCURRENCY TEST

                        Simulating:
                        Multiple users trying to
                        book SAME seat.

                        Expected:
                        Only one should succeed.
                     */
                
                Long showId = 1L;
                
                List<ShowSeat> showSeats =
                        showSeatMap.get(showId);
                
                ShowSeat targetSeat =
                        showSeats.get(0);
                
                Runnable task = () -> {
                    
                    try {
                        
                        User concurrentUser =
                                new User(
                                        System.nanoTime(),
                                        Thread.currentThread().getName()
                                );
                        
                        bookingService.bookTickets(
                                concurrentUser,
                                showMap.get(showId),
                                List.of(targetSeat)
                        );
                        
                        System.out.println(
                                Thread.currentThread().getName()
                                        + " SUCCESS"
                        );
                        
                    } catch (Exception e) {
                        
                        System.out.println(
                                Thread.currentThread().getName()
                                        + " FAILED"
                        );
                    }
                };
                
                Thread t1 =
                        new Thread(task, "USER-1");
                
                Thread t2 =
                        new Thread(task, "USER-2");
                
                t1.start();
                t2.start();
                
                break;
            
            case 5:
                
                System.out.println("EXIT");
                
                return;
            
            default:
                
                System.out.println("Invalid Option");
        }
    }
}
}
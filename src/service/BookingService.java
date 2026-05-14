package service;

import exception.SeatNotAvailableException;
import model.*;
import repository.BookingRepository;

import java.util.List;

public class BookingService {

private SeatLockService seatLockService;

private PaymentService paymentService;

private BookingRepository bookingRepository;

public BookingService(
        SeatLockService seatLockService,
        PaymentService paymentService,
        BookingRepository bookingRepository
) {
    
    this.seatLockService = seatLockService;
    
    this.paymentService = paymentService;
    
    this.bookingRepository = bookingRepository;
}

public Booking bookTickets(
        User user,
        Show show,
        List<ShowSeat> requestedSeats
) {

        /*
            STEP 1
            Lock Seats
         */
    boolean lockAcquired =
            seatLockService.lockSeats(
                    requestedSeats
            );
    
    if (!lockAcquired) {
        
        throw new SeatNotAvailableException(
                "Some seats already booked"
        );
    }

        /*
            STEP 2
            Create Booking
         */
    Booking booking =
            new Booking(
                    System.currentTimeMillis(),
                    user,
                    show,
                    requestedSeats
            );
    
    bookingRepository.save(booking);

        /*
            STEP 3
            Calculate total amount
         */
    Integer totalAmount =
            requestedSeats.stream()
                    .mapToInt(ShowSeat::getPrice)
                    .sum();

        /*
            STEP 4
            Process Payment
         */
    Payment payment =
            new Payment(
                    System.currentTimeMillis(),
                    totalAmount
            );
    
    boolean paymentSuccess =
            paymentService.processPayment(
                    payment
            );

        /*
            STEP 5
            Payment Failure
         */
    if (!paymentSuccess) {
        
        seatLockService.releaseSeats(
                requestedSeats
        );
        
        booking.failBooking();
        
        return booking;
    }

        /*
            STEP 6
            Mark Seats Booked
         */
    for (ShowSeat seat : requestedSeats) {
        
        seat.bookSeat();
    }
    
    booking.confirmBooking();
    
    booking.setPayment(payment);
    
    return booking;
}
}
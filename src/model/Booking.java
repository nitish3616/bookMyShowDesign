package model;

import enums.BookingStatus;

import java.util.List;

public class Booking {

private Long id;

private User user;

private Show show;

private List<ShowSeat> bookedSeats;

private BookingStatus bookingStatus;

private Payment payment;

public Booking(Long id,
               User user,
               Show show,
               List<ShowSeat> bookedSeats) {
    
    this.id = id;
    this.user = user;
    this.show = show;
    this.bookedSeats = bookedSeats;
    
    this.bookingStatus = BookingStatus.PENDING;
}

public void confirmBooking() {
    
    bookingStatus = BookingStatus.CONFIRMED;
}

public void failBooking() {
    
    bookingStatus = BookingStatus.FAILED;
}

public void setPayment(Payment payment) {
    
    this.payment = payment;
}
}
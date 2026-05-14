package model;


import enums.SeatType;

public class Seat {

private Long id;
private String seatNumber;
private SeatType seatType;

public Seat(Long id,
            String seatNumber,
            SeatType seatType) {
    
    this.id = id;
    this.seatNumber = seatNumber;
    this.seatType = seatType;
}

public String getSeatNumber() {
    return seatNumber;
}
}
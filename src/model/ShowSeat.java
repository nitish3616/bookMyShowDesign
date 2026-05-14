package model;



import enums.SeatStatus;

public class ShowSeat {

private Long id;

private Show show;

private Seat seat;

private Integer price;

private SeatStatus seatStatus;

/*
    IMPORTANT:

    version field can be used for
    OPTIMISTIC LOCKING.

    In DB systems:
    update seat
    where version = oldVersion

    If update count = 0
    -> concurrent modification happened.
 */
private Long version;

public ShowSeat(Long id,
                Show show,
                Seat seat,
                Integer price) {
    
    this.id = id;
    this.show = show;
    this.seat = seat;
    this.price = price;
    
    this.seatStatus = SeatStatus.AVAILABLE;
    
    this.version = 0L;
}

public synchronized boolean lockSeat() {

        /*
            PESSIMISTIC LOCKING

            synchronized keyword ensures
            only one thread can lock seat
            at a time.

            Real Production Alternatives:
            --------------------------------
            1. Redis Distributed Lock
            2. DB Row Lock
            3. Optimistic Locking
         */
    
    if (seatStatus != SeatStatus.AVAILABLE) {
        return false;
    }
    
    seatStatus = SeatStatus.LOCKED;
    
    version++;
    
    return true;
}

public synchronized void bookSeat() {
    
    seatStatus = SeatStatus.BOOKED;
    
    version++;
}

public synchronized void releaseSeat() {
    
    seatStatus = SeatStatus.AVAILABLE;
    
    version++;
}

public SeatStatus getSeatStatus() {
    return seatStatus;
}

public Seat getSeat() {
    return seat;
}

public Integer getPrice() {
    return price;
}
}
package service;

import enums.SeatStatus;
import model.ShowSeat;

import java.util.ArrayList;
import java.util.List;

public class SeatLockService {

public boolean lockSeats(
        List<ShowSeat> requestedSeats
) {

        /*
            PESSIMISTIC LOCKING IMPLEMENTATION
            ----------------------------------

            synchronized block immediately locks
            seat object.

            Only one thread can enter at a time.

            Prevents:
            ----------
            Double booking issue.

            Real Production:
            ----------------
            Single JVM:
                synchronized/ReentrantLock

            Multi Server:
                Redis Distributed Lock

            DB:
                SELECT FOR UPDATE

            Optimistic Alternative:
            -----------------------
            version column retry mechanism
         */
    
    List<ShowSeat> lockedSeats =
            new ArrayList<>();
    
    for (ShowSeat seat : requestedSeats) {
        
        synchronized (seat) {
            
            if (seat.getSeatStatus()
                    != SeatStatus.AVAILABLE) {

                    /*
                        rollback already locked seats
                     */
                for (ShowSeat lockedSeat
                        : lockedSeats) {
                    
                    lockedSeat.releaseSeat();
                }
                
                return false;
            }
            
            seat.lockSeat();
            
            lockedSeats.add(seat);
        }
    }
    
    return true;
}

public void releaseSeats(
        List<ShowSeat> seats
) {
    
    for (ShowSeat seat : seats) {
        
        seat.releaseSeat();
    }
}
}
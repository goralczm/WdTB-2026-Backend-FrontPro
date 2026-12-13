package pl.wsb.frontpro.reservation.application;

public class ReservationNotFoundException extends RuntimeException {

    public ReservationNotFoundException(Long id) {
        super("Rezerwacja " + id + " nie istnieje");
    }
}

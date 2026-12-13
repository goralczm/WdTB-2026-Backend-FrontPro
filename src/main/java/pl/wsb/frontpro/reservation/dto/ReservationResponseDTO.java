package pl.wsb.frontpro.reservation.dto;

import pl.wsb.frontpro.reservation.entity.Reservation;
import pl.wsb.frontpro.reservation.entity.ReservationStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ReservationResponseDTO {

    private final Long id;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final Integer guestsCount;
    private final BigDecimal totalPrice;
    private final ReservationStatus status;
    private final String guestName;
    private final String guestEmail;

    public ReservationResponseDTO(Long id, LocalDate checkIn, LocalDate checkOut, Integer guestsCount,
                                  BigDecimal totalPrice, ReservationStatus status,
                                  String guestName, String guestEmail) {
        this.id = id;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.guestsCount = guestsCount;
        this.totalPrice = totalPrice;
        this.status = status;
        this.guestName = guestName;
        this.guestEmail = guestEmail;
    }

    public static ReservationResponseDTO from(Reservation r) {
        return new ReservationResponseDTO(
                r.getId(),
                r.getCheckIn(),
                r.getCheckOut(),
                r.getGuestsCount(),
                r.getTotalPrice(),
                r.getStatus(),
                r.getGuest().getFirstName() + " " + r.getGuest().getLastName(),
                r.getGuest().getEmail());
    }

    public Long getId() {
        return id;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public Integer getGuestsCount() {
        return guestsCount;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getGuestEmail() {
        return guestEmail;
    }
}

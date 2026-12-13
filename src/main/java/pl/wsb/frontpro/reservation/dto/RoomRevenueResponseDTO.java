package pl.wsb.frontpro.reservation.dto;

import pl.wsb.frontpro.reservation.repository.RoomRevenue;

import java.math.BigDecimal;

public class RoomRevenueResponseDTO {

    private final String roomNumber;
    private final long reservations;
    private final BigDecimal revenue;

    public RoomRevenueResponseDTO(String roomNumber, long reservations, BigDecimal revenue) {
        this.roomNumber = roomNumber;
        this.reservations = reservations;
        this.revenue = revenue;
    }

    public static RoomRevenueResponseDTO from(RoomRevenue row) {
        return new RoomRevenueResponseDTO(row.getRoomNumber(), row.getReservations(), row.getRevenue());
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public long getReservations() {
        return reservations;
    }

    public BigDecimal getRevenue() {
        return revenue;
    }
}

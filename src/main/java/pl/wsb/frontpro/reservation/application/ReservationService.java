package pl.wsb.frontpro.reservation.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.frontpro.reservation.dto.ReservationResponseDTO;
import pl.wsb.frontpro.reservation.dto.RoomRevenueResponseDTO;
import pl.wsb.frontpro.reservation.repository.ReservationRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReservationService {

    private final ReservationRepository reservations;

    public ReservationService(ReservationRepository reservations) {
        this.reservations = reservations;
    }

    public List<ReservationResponseDTO> all() {
        return reservations.findAll().stream().map(ReservationResponseDTO::from).toList();
    }

    public List<RoomRevenueResponseDTO> revenuePerRoom() {
        return reservations.revenuePerRoom().stream().map(RoomRevenueResponseDTO::from).toList();
    }
}

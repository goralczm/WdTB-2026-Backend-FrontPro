package pl.wsb.frontpro.reservation.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.frontpro.reservation.application.ReservationService;
import pl.wsb.frontpro.reservation.dto.ReservationResponseDTO;
import pl.wsb.frontpro.reservation.dto.RoomRevenueResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @GetMapping
    public List<ReservationResponseDTO> all() {
        return service.all();
    }

    @GetMapping("/room-revenue")
    public List<RoomRevenueResponseDTO> revenuePerRoom() {
        return service.revenuePerRoom();
    }
}

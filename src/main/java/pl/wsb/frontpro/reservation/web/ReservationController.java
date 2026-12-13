package pl.wsb.frontpro.reservation.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.frontpro.reservation.application.ReservationService;
import pl.wsb.frontpro.reservation.dto.NewReservationRequestDTO;
import pl.wsb.frontpro.reservation.dto.ReservationResponseDTO;
import pl.wsb.frontpro.reservation.dto.RoomRevenueResponseDTO;

import java.net.URI;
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

    @GetMapping("/{id}")
    public ReservationResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @PostMapping
    public ResponseEntity<ReservationResponseDTO> create(@Valid @RequestBody NewReservationRequestDTO request) {
        ReservationResponseDTO created = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.getId()).toUri();
        return ResponseEntity.created(location).body(created);
    }
}

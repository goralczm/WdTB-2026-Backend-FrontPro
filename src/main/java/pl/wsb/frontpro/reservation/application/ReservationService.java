package pl.wsb.frontpro.reservation.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.frontpro.account.domain.UserAccount;
import pl.wsb.frontpro.account.repository.UserAccountRepository;
import pl.wsb.frontpro.guest.entity.Guest;
import pl.wsb.frontpro.guest.repository.GuestRepository;
import pl.wsb.frontpro.reservation.dto.NewReservationRequestDTO;
import pl.wsb.frontpro.reservation.dto.ReservationResponseDTO;
import pl.wsb.frontpro.reservation.dto.RoomRevenueResponseDTO;
import pl.wsb.frontpro.reservation.entity.Reservation;
import pl.wsb.frontpro.reservation.entity.ReservationStatus;
import pl.wsb.frontpro.reservation.repository.ReservationRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReservationService {

    private final ReservationRepository reservations;
    private final GuestRepository guests;
    private final UserAccountRepository accounts;

    public ReservationService(ReservationRepository reservations, GuestRepository guests,
                              UserAccountRepository accounts) {
        this.reservations = reservations;
        this.guests = guests;
        this.accounts = accounts;
    }

    public List<ReservationResponseDTO> all() {
        return reservations.findAll().stream().map(ReservationResponseDTO::from).toList();
    }

    public List<RoomRevenueResponseDTO> revenuePerRoom() {
        return reservations.revenuePerRoom().stream().map(RoomRevenueResponseDTO::from).toList();
    }

    public ReservationResponseDTO byId(Long id) {
        return ReservationResponseDTO.from(find(id));
    }

    @Transactional
    public ReservationResponseDTO create(NewReservationRequestDTO request) {
        Guest guest = guests.findById(request.getGuestId()).orElseThrow();
        UserAccount createdBy = accounts.findById(request.getCreatedById()).orElseThrow();
        Reservation saved = reservations.save(new Reservation(
                request.getCheckIn(), request.getCheckOut(), request.getGuestsCount(), request.getTotalPrice(),
                ReservationStatus.PENDING, LocalDateTime.now(), guest, createdBy));
        return ReservationResponseDTO.from(saved);
    }

    private Reservation find(Long id) {
        return reservations.findById(id).orElseThrow(() -> new ReservationNotFoundException(id));
    }
}

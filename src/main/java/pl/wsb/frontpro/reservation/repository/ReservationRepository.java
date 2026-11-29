package pl.wsb.frontpro.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.frontpro.reservation.entity.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByGuest_LastNameOrderByCheckInDesc(String lastName);
}

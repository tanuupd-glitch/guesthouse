package com.guesthouse.repository;

import com.guesthouse.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
    Optional<Booking> findByBookingId(String bookingId);
    Optional<Booking> findByMobile(String mobile);
}
package com.guesthouse.repository;

import com.guesthouse.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
    Optional<Booking> findByBookingId(String bookingId);
    Optional<Booking> findByMobile(String mobile);

    @Query("SELECT b.roomId FROM Booking b WHERE b.status != 'checked-out' " +
           "AND b.fromDate < :toDate AND b.toDate > :fromDate")
    List<Integer> findOverlappingRoomIds(@Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query("SELECT b FROM Booking b WHERE b.roomId = :roomId AND b.status != 'checked-out' ORDER BY b.fromDate ASC")
    List<Booking> findActiveBookingsByRoomId(@Param("roomId") int roomId);
}
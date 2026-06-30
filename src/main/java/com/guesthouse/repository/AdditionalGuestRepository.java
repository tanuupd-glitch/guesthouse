package com.guesthouse.repository;

import com.guesthouse.model.AdditionalGuest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AdditionalGuestRepository extends JpaRepository<AdditionalGuest, Integer> {
    List<AdditionalGuest> findByBookingId(String bookingId);
}
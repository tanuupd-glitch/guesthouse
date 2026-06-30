package com.guesthouse.repository;

import com.guesthouse.model.Guest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface GuestRepository extends JpaRepository<Guest, Integer> {
    Optional<Guest> findByMobile(String mobile);
    Optional<Guest> findByMobileAndReferenceCode(String mobile, String referenceCode);
}
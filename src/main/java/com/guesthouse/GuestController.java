package com.guesthouse;

import com.guesthouse.model.Booking;
import com.guesthouse.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class GuestController {

    @Autowired
    private BookingRepository bookingRepository;

    @GetMapping("/guests")
    public String guestList(Authentication authentication, Model model) {
        boolean isAdmin = authentication.getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_ADMIN"));

        model.addAttribute("isAdmin", isAdmin);

        if (isAdmin) {
            List<Booking> bookings = bookingRepository.findAll();
            model.addAttribute("bookings", bookings);
        }

        return "guests";
    }

    @GetMapping("/guests/search")
    public String searchGuests(@RequestParam(required = false) String query,
                                Authentication authentication,
                                Model model) {
        boolean isAdmin = authentication.getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_ADMIN"));

        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("query", query);

        if (isAdmin && query != null && !query.isEmpty()) {
            List<Booking> allBookings = bookingRepository.findAll();
            List<Booking> filtered = allBookings.stream()
                    .filter(b -> (b.getName() != null && b.getName().toLowerCase().contains(query.toLowerCase()))
                            || (b.getMobile() != null && b.getMobile().contains(query)))
                    .collect(Collectors.toList());
            model.addAttribute("bookings", filtered);
        } else if (isAdmin) {
            model.addAttribute("bookings", bookingRepository.findAll());
        }

        return "guests";
    }
}
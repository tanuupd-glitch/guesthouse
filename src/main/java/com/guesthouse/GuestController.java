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
        model.addAttribute("statusFilter", "all");

        if (isAdmin) {
            List<Booking> bookings = bookingRepository.findAll();
            model.addAttribute("bookings", bookings);
        }

        return "guests";
    }

    @GetMapping("/guests/search")
    public String searchGuests(@RequestParam(required = false) String query,
                                @RequestParam(required = false, defaultValue = "all") String statusFilter,
                                Authentication authentication,
                                Model model) {
        boolean isAdmin = authentication.getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_ADMIN"));

        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("query", query);
        model.addAttribute("statusFilter", statusFilter);

        if (isAdmin) {
            List<Booking> allBookings = bookingRepository.findAll();

            List<Booking> filtered = allBookings.stream()
                    .filter(b -> query == null || query.isEmpty()
                            || (b.getName() != null && b.getName().toLowerCase().contains(query.toLowerCase()))
                            || (b.getMobile() != null && b.getMobile().contains(query)))
                    .filter(b -> statusFilter.equals("all") || statusFilter.equals(b.getStatus()))
                    .collect(Collectors.toList());

            model.addAttribute("bookings", filtered);
        }

        return "guests";
    }
}
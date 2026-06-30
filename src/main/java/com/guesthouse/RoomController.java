package com.guesthouse;

import com.guesthouse.model.Booking;
import com.guesthouse.model.Room;
import com.guesthouse.repository.BookingRepository;
import com.guesthouse.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

@Controller
public class RoomController {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @GetMapping("/rooms")
    public String roomsPage(Authentication authentication, Model model) {
        boolean isAdmin = authentication.getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_ADMIN"));

        model.addAttribute("isAdmin", isAdmin);

        if (isAdmin) {
            List<Room> rooms = roomRepository.findAll();

            Map<Integer, List<Booking>> roomBookingsMap = new java.util.HashMap<>();
            for (Room room : rooms) {
                roomBookingsMap.put(room.getId(), bookingRepository.findActiveBookingsByRoomId(room.getId()));
            }

            Map<Integer, List<Room>> roomsByFloor = rooms.stream()
                    .collect(Collectors.groupingBy(Room::getFloorNumber, TreeMap::new, Collectors.toList()));

            model.addAttribute("rooms", rooms);
            model.addAttribute("roomBookingsMap", roomBookingsMap);
            model.addAttribute("roomsByFloor", roomsByFloor);
        }

        return "rooms";
    }

    @PostMapping("/rooms/search")
    public String searchBooking(@RequestParam(required = false) String bookingId,
                                 @RequestParam(required = false) String mobile,
                                 Authentication authentication,
                                 Model model) {

        boolean isAdmin = authentication.getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_ADMIN"));
        model.addAttribute("isAdmin", isAdmin);

        Optional<Booking> booking = Optional.empty();

        if (bookingId != null && !bookingId.isEmpty()) {
            booking = bookingRepository.findByBookingId(bookingId);
        } else if (mobile != null && !mobile.isEmpty()) {
            booking = bookingRepository.findByMobile(mobile);
        }

        if (booking.isPresent()) {
            model.addAttribute("booking", booking.get());
        } else {
            model.addAttribute("error", "No booking found. Please check your Booking ID or Mobile Number.");
        }

        return "rooms";
    }

    @GetMapping("/rooms/forceCheckout")
    public String forceCheckoutRedirect(@RequestParam int roomId) {
        return "redirect:/checkout/byRoom?roomId=" + roomId;
    }
}
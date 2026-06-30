package com.guesthouse;

import com.guesthouse.model.Booking;
import com.guesthouse.model.Room;
import com.guesthouse.repository.BookingRepository;
import com.guesthouse.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
public class CheckinController {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private RoomRepository roomRepository;

    @GetMapping("/checkin")
    public String checkinPage() {
        return "checkin";
    }

    @PostMapping("/checkin/search")
    public String searchBooking(@RequestParam String searchValue, Model model) {
        Optional<Booking> booking = bookingRepository.findByBookingId(searchValue);
        if (booking.isEmpty()) {
            booking = bookingRepository.findByMobile(searchValue);
        }

        if (booking.isEmpty()) {
            model.addAttribute("error", "No booking found with that Booking ID or Mobile Number.");
            return "checkin";
        }

        Booking b = booking.get();

        if (b.getActualCheckinDate() != null) {
            model.addAttribute("error", "This guest has already checked in.");
            return "checkin";
        }

        List<Room> availableRooms = roomRepository.findByRoomTypeAndStatus(b.getRoomType(), "available");
        model.addAttribute("booking", b);
        model.addAttribute("availableRooms", availableRooms);
        return "checkin";
    }

    @PostMapping("/checkin/confirm")
    public String confirmCheckin(@RequestParam String bookingId,
                                  @RequestParam int roomId,
                                  @RequestParam int expectedDays,
                                  @RequestParam(required = false) String luggageDetails,
                                  @RequestParam(required = false) String meals,
                                  @RequestParam(required = false) String vehicleNumber,
                                  @RequestParam(required = false) String vehicleType,
                                  @RequestParam String idProofType,
                                  @RequestParam String idProofNumber,
                                  Model model) {

        Optional<Booking> bookingOpt = bookingRepository.findByBookingId(bookingId);
        if (bookingOpt.isEmpty()) {
            model.addAttribute("error", "Booking not found.");
            return "checkin";
        }

        Booking booking = bookingOpt.get();
        booking.setRoomId(roomId);
        booking.setExpectedDays(expectedDays);
        booking.setLuggageDetails(luggageDetails);
        booking.setMeals(meals);
        booking.setVehicleNumber(vehicleNumber);
        booking.setVehicleType(vehicleType);
        booking.setIdProofType(idProofType);
        booking.setIdProofNumber(idProofNumber);
        booking.setActualCheckinDate(LocalDate.now());
        booking.setStatus("checked-in");
        bookingRepository.save(booking);

        Room room = roomRepository.findById(roomId).orElse(null);
        if (room != null) {
            room.setStatus("occupied");
            roomRepository.save(room);
        }

        model.addAttribute("success", true);
        return "checkin";
    }
}
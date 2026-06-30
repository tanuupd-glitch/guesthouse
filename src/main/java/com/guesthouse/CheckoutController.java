package com.guesthouse;

import com.guesthouse.model.Booking;
import com.guesthouse.model.Feedback;
import com.guesthouse.model.Room;
import com.guesthouse.repository.BookingRepository;
import com.guesthouse.repository.FeedbackRepository;
import com.guesthouse.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Controller
public class CheckoutController {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private FeedbackRepository feedbackRepository;

    @GetMapping("/checkout")
    public String checkoutPage() {
        return "checkout";
    }

    @PostMapping("/checkout/search")
    public String searchBooking(@RequestParam String searchValue, Model model) {
        Optional<Booking> booking = bookingRepository.findByBookingId(searchValue);
        if (booking.isEmpty()) {
            booking = bookingRepository.findByMobile(searchValue);
        }

        if (booking.isEmpty()) {
            model.addAttribute("error", "No booking found with that Booking ID or Mobile Number.");
            return "checkout";
        }

        Booking b = booking.get();

        if (b.getActualCheckinDate() == null) {
            model.addAttribute("error", "This guest has not checked in yet.");
            return "checkout";
        }

        if (b.getActualCheckoutDate() != null) {
            model.addAttribute("error", "This guest has already checked out.");
            return "checkout";
        }

        model.addAttribute("booking", b);
        return "checkout";
    }

    @GetMapping("/checkout/byRoom")
    public String checkoutByRoom(@RequestParam int roomId, Model model) {
        List<Booking> allBookings = bookingRepository.findAll();
        Optional<Booking> booking = allBookings.stream()
                .filter(b -> b.getRoomId() == roomId && b.getActualCheckinDate() != null && b.getActualCheckoutDate() == null)
                .findFirst();

        if (booking.isEmpty()) {
            model.addAttribute("error", "No active checked-in guest found for this room.");
            return "checkout";
        }

        model.addAttribute("booking", booking.get());
        return "checkout";
    }

    @PostMapping("/checkout/confirm")
    public String confirmCheckout(@RequestParam String bookingId,
                                   @RequestParam int rating,
                                   @RequestParam int cleanlinessRating,
                                   @RequestParam int staffRating,
                                   @RequestParam int foodRating,
                                   @RequestParam(required = false) String comments,
                                   Model model) {

        Optional<Booking> bookingOpt = bookingRepository.findByBookingId(bookingId);
        if (bookingOpt.isEmpty()) {
            model.addAttribute("error", "Booking not found.");
            return "checkout";
        }

        Booking booking = bookingOpt.get();
        booking.setActualCheckoutDate(LocalDate.now());
        booking.setStatus("checked-out");
        bookingRepository.save(booking);

        Room room = roomRepository.findById(booking.getRoomId()).orElse(null);
        if (room != null) {
            room.setStatus("available");
            roomRepository.save(room);
        }

        Feedback feedback = new Feedback();
        feedback.setBookingId(bookingId);
        feedback.setRating(rating);
        feedback.setCleanlinessRating(cleanlinessRating);
        feedback.setStaffRating(staffRating);
        feedback.setFoodRating(foodRating);
        feedback.setComments(comments);
        feedback.setSubmittedAt(LocalDateTime.now());
        feedbackRepository.save(feedback);

        model.addAttribute("success", true);
        return "checkout";
    }
}
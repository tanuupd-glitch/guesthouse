package com.guesthouse;

import com.guesthouse.model.Booking;
import com.guesthouse.model.Feedback;
import com.guesthouse.repository.BookingRepository;
import com.guesthouse.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
public class FeedbackController {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired
    private BookingRepository bookingRepository;

    public static class FeedbackView {
        public String bookingId;
        public String guestName;
        public Integer rating;
        public Integer cleanlinessRating;
        public Integer staffRating;
        public Integer foodRating;
        public String comments;
        public Object submittedAt;
    }

    @GetMapping("/feedback")
    public String feedbackPage(@RequestParam(required = false, defaultValue = "all") String ratingFilter,
                                @RequestParam(required = false, defaultValue = "newest") String sortBy,
                                Model model) {

        List<Feedback> allFeedback = feedbackRepository.findAll();

        List<Feedback> filtered = allFeedback.stream()
                .filter(f -> ratingFilter.equals("all") || String.valueOf(f.getRating()).equals(ratingFilter))
                .collect(Collectors.toList());

        switch (sortBy) {
            case "oldest":
                filtered.sort(Comparator.comparing(Feedback::getSubmittedAt));
                break;
            case "highest":
                filtered.sort(Comparator.comparing(Feedback::getRating).reversed());
                break;
            case "lowest":
                filtered.sort(Comparator.comparing(Feedback::getRating));
                break;
            case "newest":
            default:
                filtered.sort(Comparator.comparing(Feedback::getSubmittedAt).reversed());
                break;
        }

        List<FeedbackView> views = filtered.stream().map(f -> {
            FeedbackView v = new FeedbackView();
            v.bookingId = f.getBookingId();
            Optional<Booking> booking = bookingRepository.findByBookingId(f.getBookingId());
            v.guestName = booking.map(Booking::getName).orElse("Unknown Guest");
            v.rating = f.getRating();
            v.cleanlinessRating = f.getCleanlinessRating();
            v.staffRating = f.getStaffRating();
            v.foodRating = f.getFoodRating();
            v.comments = f.getComments();
            v.submittedAt = f.getSubmittedAt();
            return v;
        }).collect(Collectors.toList());

        double avgRating = allFeedback.stream().mapToInt(Feedback::getRating).average().orElse(0);
        double avgCleanliness = allFeedback.stream().mapToInt(Feedback::getCleanlinessRating).average().orElse(0);
        double avgStaff = allFeedback.stream().mapToInt(Feedback::getStaffRating).average().orElse(0);
        double avgFood = allFeedback.stream().mapToInt(Feedback::getFoodRating).average().orElse(0);

        model.addAttribute("feedbackList", views);
        model.addAttribute("totalFeedback", allFeedback.size());
        model.addAttribute("avgRating", String.format("%.1f", avgRating));
        model.addAttribute("avgCleanliness", String.format("%.1f", avgCleanliness));
        model.addAttribute("avgStaff", String.format("%.1f", avgStaff));
        model.addAttribute("avgFood", String.format("%.1f", avgFood));
        model.addAttribute("ratingFilter", ratingFilter);
        model.addAttribute("sortBy", sortBy);

        return "feedback";
    }
}
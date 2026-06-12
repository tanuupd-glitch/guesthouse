package com.guesthouse;

import com.guesthouse.model.Booking;
import com.guesthouse.model.Room;
import com.guesthouse.repository.BookingRepository;
import com.guesthouse.repository.RoomRepository;
import com.guesthouse.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class BookingController {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private EmailService emailService;

    @GetMapping("/booking")
    public String bookingPage() {
        return "booking";
    }

    @PostMapping("/booking/search")
    public String searchRooms(@RequestParam String name,
                               @RequestParam String mobile,
                               @RequestParam(required = false) String email,
                               @RequestParam(required = false) String address,
                               @RequestParam(required = false) String city,
                               @RequestParam(required = false) String location,
                               @RequestParam(required = false) String employeeId,
                               @RequestParam(required = false) String designation,
                               @RequestParam(required = false) String department,
                               @RequestParam(required = false) String referenceCode,
                               @RequestParam String roomType,
                               @RequestParam int noOfPersons,
                               @RequestParam String fromDate,
                               @RequestParam String toDate,
                               Model model) {

        List<Room> availableRooms = roomRepository.findByRoomTypeAndStatus(roomType, "available");

        Booking formData = new Booking();
        formData.setName(name);
        formData.setMobile(mobile);
        formData.setEmail(email);
        formData.setAddress(address);
        formData.setCity(city);
        formData.setLocation(location);
        formData.setEmployeeId(employeeId);
        formData.setDesignation(designation);
        formData.setDepartment(department);
        formData.setReferenceCode(referenceCode);
        formData.setRoomType(roomType);
        formData.setNoOfPersons(noOfPersons);
        formData.setFromDate(LocalDate.parse(fromDate));
        formData.setToDate(LocalDate.parse(toDate));

        model.addAttribute("availableRooms", availableRooms);
        model.addAttribute("formData", formData);

        if (availableRooms.isEmpty()) {
            model.addAttribute("error", "No rooms available for the selected type and dates.");
        }

        return "booking";
    }

    @PostMapping("/booking/confirm")
    public String confirmBooking(@RequestParam int roomId,
                                  @RequestParam String name,
                                  @RequestParam(required = false) String email,
                                  @RequestParam String mobile,
                                  @RequestParam(required = false) String address,
                                  @RequestParam(required = false) String city,
                                  @RequestParam(required = false) String location,
                                  @RequestParam(required = false) String employeeId,
                                  @RequestParam(required = false) String designation,
                                  @RequestParam(required = false) String department,
                                  @RequestParam(required = false) String referenceCode,
                                  @RequestParam String roomType,
                                  @RequestParam int noOfPersons,
                                  @RequestParam String fromDate,
                                  @RequestParam String toDate,
                                  Model model) {

        String bookingId = "GH" + System.currentTimeMillis();

        Booking booking = new Booking();
        booking.setBookingId(bookingId);
        booking.setName(name);
        booking.setMobile(mobile);
        booking.setEmail(email);
        booking.setAddress(address);
        booking.setCity(city);
        booking.setLocation(location);
        booking.setEmployeeId(employeeId);
        booking.setDesignation(designation);
        booking.setDepartment(department);
        booking.setReferenceCode(referenceCode);
        booking.setRoomType(roomType);
        booking.setNoOfPersons(noOfPersons);
        booking.setFromDate(LocalDate.parse(fromDate));
        booking.setToDate(LocalDate.parse(toDate));
        booking.setRoomId(roomId);
        booking.setStatus("confirmed");

        bookingRepository.save(booking);

        Room room = roomRepository.findById(roomId).orElse(null);
        if (room != null) {
            room.setStatus("occupied");
            roomRepository.save(room);
        }

        // Send confirmation email
        if (email != null && !email.isEmpty()) {
            emailService.sendBookingConfirmation(email, name, bookingId, roomType, fromDate, toDate);
        }

        model.addAttribute("bookingId", bookingId);
        return "booking";
    }
}
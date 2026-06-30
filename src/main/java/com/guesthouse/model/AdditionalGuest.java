package com.guesthouse.model;

import jakarta.persistence.*;

@Entity
@Table(name = "additional_guests")
public class AdditionalGuest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "booking_id")
    private String bookingId;

    @Column(name = "guest_name")
    private String guestName;

    @Column(name = "aadhar_number")
    private String aadharNumber;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }

    public String getAadharNumber() { return aadharNumber; }
    public void setAadharNumber(String aadharNumber) { this.aadharNumber = aadharNumber; }
}
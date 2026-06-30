package com.guesthouse.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "booking_id")
    private String bookingId;

    private String name;
    private String mobile;
    private String email;
    private String address;
    private String city;
    private String location;

    @Column(name = "employee_id")
    private String employeeId;

    private String designation;
    private String department;

    @Column(name = "reference_code")
    private String referenceCode;

    @Column(name = "room_type")
    private String roomType;

    @Column(name = "no_of_persons")
    private int noOfPersons;

    @Column(name = "from_date")
    private LocalDate fromDate;

    @Column(name = "to_date")
    private LocalDate toDate;

    @Column(name = "room_id")
    private int roomId;

    private String status;

    @Column(name = "actual_checkin_date")
    private LocalDate actualCheckinDate;

    @Column(name = "actual_checkout_date")
    private LocalDate actualCheckoutDate;

    @Column(name = "luggage_details")
    private String luggageDetails;

    private String meals;

    @Column(name = "expected_days")
    private Integer expectedDays;

    @Column(name = "vehicle_number")
    private String vehicleNumber;

    @Column(name = "vehicle_type")
    private String vehicleType;

    @Column(name = "id_proof_type")
    private String idProofType;

    @Column(name = "id_proof_number")
    private String idProofNumber;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getReferenceCode() { return referenceCode; }
    public void setReferenceCode(String referenceCode) { this.referenceCode = referenceCode; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    public int getNoOfPersons() { return noOfPersons; }
    public void setNoOfPersons(int noOfPersons) { this.noOfPersons = noOfPersons; }

    public LocalDate getFromDate() { return fromDate; }
    public void setFromDate(LocalDate fromDate) { this.fromDate = fromDate; }

    public LocalDate getToDate() { return toDate; }
    public void setToDate(LocalDate toDate) { this.toDate = toDate; }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getActualCheckinDate() { return actualCheckinDate; }
    public void setActualCheckinDate(LocalDate actualCheckinDate) { this.actualCheckinDate = actualCheckinDate; }

    public LocalDate getActualCheckoutDate() { return actualCheckoutDate; }
    public void setActualCheckoutDate(LocalDate actualCheckoutDate) { this.actualCheckoutDate = actualCheckoutDate; }

    public String getLuggageDetails() { return luggageDetails; }
    public void setLuggageDetails(String luggageDetails) { this.luggageDetails = luggageDetails; }

    public String getMeals() { return meals; }
    public void setMeals(String meals) { this.meals = meals; }

    public Integer getExpectedDays() { return expectedDays; }
    public void setExpectedDays(Integer expectedDays) { this.expectedDays = expectedDays; }

    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public String getIdProofType() { return idProofType; }
    public void setIdProofType(String idProofType) { this.idProofType = idProofType; }

    public String getIdProofNumber() { return idProofNumber; }
    public void setIdProofNumber(String idProofNumber) { this.idProofNumber = idProofNumber; }
}
package com.example.it211ss4bt5.model;

import java.time.LocalDateTime;

public class Booking {
    private String id;
    private String tripId;
    private String passengerName;
    private String passengerPhone;
    private int numberOfSeats;
    private double totalPrice;
    private LocalDateTime bookingTime;
    private String status; // e.g., "CONFIRMED", "CANCELLED"

    public Booking(String id, String tripId, String passengerName, String passengerPhone, int numberOfSeats, double totalPrice, LocalDateTime bookingTime, String status) {
        this.id = id;
        this.tripId = tripId;
        this.passengerName = passengerName;
        this.passengerPhone = passengerPhone;
        this.numberOfSeats = numberOfSeats;
        this.totalPrice = totalPrice;
        this.bookingTime = bookingTime;
        this.status = status;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTripId() { return tripId; }
    public void setTripId(String tripId) { this.tripId = tripId; }
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public String getPassengerPhone() { return passengerPhone; }
    public void setPassengerPhone(String passengerPhone) { this.passengerPhone = passengerPhone; }
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

package com.example.it211ss4bt5.controller;

import com.example.it211ss4bt5.model.Booking;
import com.example.it211ss4bt5.model.BusTrip;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1")
public class BusTripController {

    private List<BusTrip> trips = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public BusTripController() {
        // Dữ liệu mẫu
        trips.add(new BusTrip("1", "Ha Noi", "Ho Chi Minh", LocalDateTime.now().plusDays(1), 800000, 40));
        trips.add(new BusTrip("2", "Ha Noi", "Da Nang", LocalDateTime.now().plusDays(2), 500000, 35));
        trips.add(new BusTrip("3", "Sai Gon", "Da Lat", LocalDateTime.now().plusHours(5), 300000, 10));
    }

    // 1. Lấy danh sách tất cả chuyến xe
    @GetMapping("/trips")
    public List<BusTrip> getAllTrips() {
        return trips;
    }

    // 2. Lấy chi tiết một chuyến xe theo ID
    @GetMapping("/trips/{id}")
    public ResponseEntity<BusTrip> getTripById(@PathVariable String id) {
        return trips.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Tìm chuyến xe theo tuyến đường
    @GetMapping("/trips/search")
    public List<BusTrip> searchTrips(@RequestParam String origin, @RequestParam String destination) {
        return trips.stream()
                .filter(t -> t.getOrigin().equalsIgnoreCase(origin) && t.getDestination().equalsIgnoreCase(destination))
                .collect(Collectors.toList());
    }

    // 4. Đặt vé mới
    @PostMapping("/bookings")
    public ResponseEntity<Booking> createBooking(@RequestBody Booking request) {
        BusTrip trip = trips.stream()
                .filter(t -> t.getId().equals(request.getTripId()))
                .findFirst()
                .orElse(null);

        if (trip == null || trip.getAvailableSeats() < request.getNumberOfSeats()) {
            return ResponseEntity.badRequest().build();
        }

        // Cập nhật số ghế trống
        trip.setAvailableSeats(trip.getAvailableSeats() - request.getNumberOfSeats());

        Booking newBooking = new Booking(
                UUID.randomUUID().toString(),
                request.getTripId(),
                request.getPassengerName(),
                request.getPassengerPhone(),
                request.getNumberOfSeats(),
                trip.getPrice() * request.getNumberOfSeats(),
                LocalDateTime.now(),
                "CONFIRMED"
        );
        bookings.add(newBooking);
        return ResponseEntity.ok(newBooking);
    }

    // 5. Hủy vé
    @DeleteMapping("/bookings/{id}")
    public ResponseEntity<Void> cancelBooking(@PathVariable String id) {
        Booking booking = bookings.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (booking == null) return ResponseEntity.notFound().build();

        // Hoàn lại số ghế cho chuyến xe
        trips.stream()
                .filter(t -> t.getId().equals(booking.getTripId()))
                .findFirst()
                .ifPresent(t -> t.setAvailableSeats(t.getAvailableSeats() + booking.getNumberOfSeats()));

        booking.setStatus("CANCELLED");
        return ResponseEntity.noContent().build();
    }

    // 6. Cập nhật thông tin hành khách
    @PatchMapping("/bookings/{id}")
    public ResponseEntity<Booking> updatePassengerInfo(@PathVariable String id, @RequestBody Booking updateInfo) {
        Booking booking = bookings.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (booking == null) return ResponseEntity.notFound().build();

        if (updateInfo.getPassengerName() != null) booking.setPassengerName(updateInfo.getPassengerName());
        if (updateInfo.getPassengerPhone() != null) booking.setPassengerPhone(updateInfo.getPassengerPhone());

        return ResponseEntity.ok(booking);
    }
}

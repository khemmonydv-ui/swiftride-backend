
package com.swiftride.service;

import com.swiftride.entity.BookingSeat;
import com.swiftride.repository.BookingSeatRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BookingSeatService {

    private final BookingSeatRepository bookingSeatRepository;

    // Constructor Injection
    public BookingSeatService(BookingSeatRepository bookingSeatRepository) {
        this.bookingSeatRepository = bookingSeatRepository;
    }

    // Get all booking seats
    public List<BookingSeat> getAllBookingSeats() {
        return bookingSeatRepository.findAll();
    }

    // Get booking seat by ID
    public BookingSeat getBookingSeatById(Long id) {
        return bookingSeatRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Booking seat not found with ID: " + id
                        )
                );
    }

    // Create new booking seat
    public BookingSeat createBookingSeat(BookingSeat bookingSeat) {
        return bookingSeatRepository.save(bookingSeat);
    }

    // Update booking seat
    public BookingSeat updateBookingSeat(
            Long id,
            BookingSeat bookingSeatDetails) {

        BookingSeat existingBookingSeat = getBookingSeatById(id);

        existingBookingSeat.setBooking(
                bookingSeatDetails.getBooking()
        );

        existingBookingSeat.setScheduleId(
                bookingSeatDetails.getScheduleId()
        );

        existingBookingSeat.setSeatNumber(
                bookingSeatDetails.getSeatNumber()
        );

        existingBookingSeat.setPrice(
                bookingSeatDetails.getPrice()
        );

        return bookingSeatRepository.save(existingBookingSeat);
    }

    // Delete booking seat
    public void deleteBookingSeat(Long id) {

        BookingSeat bookingSeat = getBookingSeatById(id);

        bookingSeatRepository.delete(bookingSeat);
    }
}

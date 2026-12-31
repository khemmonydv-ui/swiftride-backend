
package com.swiftride.controller;

import com.swiftride.entity.BookingSeat;
import com.swiftride.service.BookingSeatService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("       ")
@CrossOrigin(origins = "http://localhost:3000")
public class BookingSeatController {

    private final BookingSeatService bookingSeatService;

    // Constructor Injection
    public BookingSeatController(
            BookingSeatService bookingSeatService) {
        this.bookingSeatService = bookingSeatService;
    }

    // GET: Get all booking seats
    @GetMapping
    public ResponseEntity<List<BookingSeat>> getAllBookingSeats() {

        return ResponseEntity.ok(
                bookingSeatService.getAllBookingSeats()
        );
    }

    // GET: Get booking seat by ID
    @GetMapping("/{id}")
    public ResponseEntity<BookingSeat> getBookingSeatById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookingSeatService.getBookingSeatById(id)
        );
    }

    // POST: Create new booking seat
    @PostMapping
    public ResponseEntity<BookingSeat> createBookingSeat(
            @RequestBody BookingSeat bookingSeat) {

        BookingSeat savedBookingSeat =
                bookingSeatService.createBookingSeat(bookingSeat);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedBookingSeat);
    }

    // PUT: Update booking seat
    @PutMapping("/{id}")
    public ResponseEntity<BookingSeat> updateBookingSeat(
            @PathVariable Long id,
            @RequestBody BookingSeat bookingSeat) {

        BookingSeat updatedBookingSeat =
                bookingSeatService.updateBookingSeat(id, bookingSeat);

        return ResponseEntity.ok(updatedBookingSeat);
    }

    // DELETE: Delete booking seat
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBookingSeat(
            @PathVariable Long id) {

        bookingSeatService.deleteBookingSeat(id);

        return ResponseEntity.noContent().build();
    }
}

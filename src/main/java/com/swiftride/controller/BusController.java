package com.swiftride.controller;

import com.swiftride.exception.Errors;
import com.swiftride.model.Bus;
import com.swiftride.repository.BusRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

//   GET    /api/admin/buses        -> list all buses
//   GET    /api/admin/buses/5      -> one bus
//   POST   /api/admin/buses        -> create a bus
//   PUT    /api/admin/buses/5      -> change bus 5
//   DELETE /api/admin/buses/5      -> delete bus 5
@RestController
@RequestMapping("/api/admin/buses")
public class BusController {

    private final BusRepository repository;

    public BusController(BusRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Bus> findAll() {
        return repository.findAllByOrderByIdDesc();
    }

    @GetMapping("/{id}")
    public Bus findOne(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> Errors.notFound("Bus"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)           // answer code 201 = "created"
    public Bus create(@Valid @RequestBody Bus bus) {
        bus.setId(null);                          // a new bus never has an id yet
        return repository.save(bus);              // save into MySQL
    }

    // Edit: load the bus from the database, change its fields, save.
    // (So "create_at" stays the same as before.)
    @PutMapping("/{id}")
    public Bus update(@PathVariable Long id, @Valid @RequestBody Bus data) {
        Bus bus = findOne(id);
        bus.setBusNumber(data.getBusNumber());
        bus.setPlateNumber(data.getPlateNumber());
        bus.setBusType(data.getBusType());
        bus.setTotalSeats(data.getTotalSeats());
        bus.setStatus(data.getStatus());
        return repository.save(bus);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)        // answer code 204 = "done, nothing to return"
    public void delete(@PathVariable Long id) {
        findOne(id);
        repository.deleteById(id);
    }
}
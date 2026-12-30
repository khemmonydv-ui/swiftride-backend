package com.swiftride.repository;

import com.swiftride.model.Bus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository already gives: findAll(), findById(), save(), deleteById() ...
// The extra method: Spring writes the SQL from its name (newest bus first).
public interface BusRepository extends JpaRepository<Bus, Long> {

    List<Bus> findAllByOrderByIdDesc();
}
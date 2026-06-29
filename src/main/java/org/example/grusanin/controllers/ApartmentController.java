package org.example.grusanin.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.grusanin.entities.Apartment;

import org.example.grusanin.exeptions.ResourceNotFoundException;
import org.example.grusanin.service.ApartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/apartments")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ApartmentController {

    private final ApartmentService apartmentService;


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Apartment>> getApartmentsByUserId(@PathVariable Long userId) {
       List<Apartment> apartments = apartmentService.getApartmentByUserID(userId);
       return ResponseEntity.ok(apartments);
    }


    @PostMapping("/user/{userId}")
    public ResponseEntity<?> addApartment(@PathVariable Long userId, @Valid @RequestBody Apartment apartment) {
            Apartment savedApartment = apartmentService.addApartment(userId, apartment);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedApartment);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteApartment(@PathVariable Long id) {
        apartmentService.deleteApartment(id);
        return ResponseEntity.noContent().build();
    }
}

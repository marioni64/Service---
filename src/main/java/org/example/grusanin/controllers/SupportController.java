package org.example.grusanin.controllers;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.grusanin.entities.SupportTicket;
import org.example.grusanin.service.SupportService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/support")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class SupportController {

    private final SupportService supportService;

    @PostMapping("/{userId}")
    public ResponseEntity<?> create(@PathVariable Long userId, @Valid @RequestBody SupportTicket dto) {

            SupportTicket supportTicket = supportService.createTicket(userId, dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(supportTicket);



    }


}

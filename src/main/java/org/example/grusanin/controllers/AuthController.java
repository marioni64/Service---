package org.example.grusanin.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.grusanin.DTO.LoginHomeDto;
import org.example.grusanin.DTO.RegisterRequestDto;
import org.example.grusanin.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;


    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequestDto dto) {

            var response = authService.registerUser(dto);
            return ResponseEntity.ok(response);


    }




    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginHomeDto loginDto){


            var response = authService.login(loginDto);
            return ResponseEntity.ok(response);

    }

}

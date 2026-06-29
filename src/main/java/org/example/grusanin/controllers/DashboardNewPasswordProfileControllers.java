package org.example.grusanin.controllers;


import lombok.RequiredArgsConstructor;
import org.example.grusanin.DTO.ProfileDto;
import org.example.grusanin.DTO.ReplacePasswordDto;
import org.example.grusanin.service.PasswordProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class DashboardNewPasswordProfileControllers {

    private final PasswordProfileService passwordProfileServiced;


    @PutMapping("/{id}/password")
    public ResponseEntity<?> replacePassword(@PathVariable Long id, @RequestBody ReplacePasswordDto dto){
            passwordProfileServiced.replacePassword(id, dto);
            return ResponseEntity.ok().body("Password has been changed successfully");

    }

    @PutMapping("/{id}/profile")
    public ResponseEntity<?> replaceProfile(@PathVariable Long id, @RequestBody ProfileDto dto){
        passwordProfileServiced.replaceProfile(id, dto);
        return ResponseEntity.ok().body("Profile has been changed successfully");
    }
}

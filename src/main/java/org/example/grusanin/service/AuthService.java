package org.example.grusanin.service;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.grusanin.DTO.AuthResponseDto;
import org.example.grusanin.DTO.LoginHomeDto;
import org.example.grusanin.DTO.LoginRequestDto;
import org.example.grusanin.DTO.RegisterRequestDto;
import org.example.grusanin.entities.User;
import org.example.grusanin.exeptions.BusinessValidationException;
import org.example.grusanin.exeptions.ResourceNotFoundException;
import org.example.grusanin.repositories.UserRepository;
import org.springframework.context.annotation.Scope;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Scope("prototype")
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;



    @Transactional
    public AuthResponseDto registerUser(RegisterRequestDto dto) {
        if (userRepository.findByEmail(dto.getEmail()).isPresent()){
            throw new ResourceNotFoundException("Email already exists");
        }

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        User savedUser = userRepository.save(user);

        LoginRequestDto userDto = new LoginRequestDto(savedUser.getId(), savedUser.getName(), savedUser.getEmail());

        return new AuthResponseDto("authToken", savedUser.getId(), savedUser.getEmail(), savedUser.getName(), userDto);

    }

    @Transactional
    public AuthResponseDto login(LoginHomeDto loginDto) {
        User user = userRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new BusinessValidationException("Invalid email"));

        if(!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())){
            throw new BusinessValidationException("Invalid password");
        }

        LoginRequestDto userDto = new LoginRequestDto(user.getId(), user.getName(), user.getEmail());
        return new AuthResponseDto("authToken", user.getId(), user.getEmail(), user.getName(), userDto);
    }

}

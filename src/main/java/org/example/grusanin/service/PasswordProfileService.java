package org.example.grusanin.service;

import lombok.RequiredArgsConstructor;
import org.example.grusanin.DTO.ProfileDto;
import org.example.grusanin.DTO.ReplacePasswordDto;
import org.example.grusanin.entities.User;
import org.example.grusanin.exeptions.BusinessValidationException;
import org.example.grusanin.exeptions.ResourceNotFoundException;
import org.example.grusanin.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PasswordProfileService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void replacePassword(Long userId,  ReplacePasswordDto dto){

        User user = userRepository.findById(userId).orElseThrow(
                () -> new ResourceNotFoundException("Пользователь с id: " + userId + " не найден")
        );

        if(!passwordEncoder.matches(dto.getOldPassword(), user.getPassword())){
            throw new BusinessValidationException("Введен неверный старый пароль");
        }
        if(passwordEncoder.matches(dto.getNewPassword(), user.getPassword())){
            throw new BusinessValidationException("Новый пароль не может совпадать со старым");
        }

        String encodedPassword = passwordEncoder.encode(dto.getNewPassword());
        user.setPassword(encodedPassword);
        userRepository.save(user);

    }

    @Transactional
    public User replaceProfile(Long id, ProfileDto profileDto){

        if (profileDto.getName() == null || profileDto.getName().isBlank()) {
            throw new BusinessValidationException("Имя не может быть пустым или состоять из одних пробелов");
        }

        if (profileDto.getEmail() == null || profileDto.getEmail().isBlank()) {
            throw new BusinessValidationException("Email не может быть пустым или состоять из одних пробелов");
        }

        User user = userRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Пользователь с id: " + id + " не найден")
        );

        boolean isNameSame = user.getName().equals(profileDto.getName());
        boolean isEmailSame = user.getEmail().equals(profileDto.getEmail());

        if (isNameSame && isEmailSame) {
            throw new BusinessValidationException("Новые данные совпадают со старыми. Ничего не изменилось.");
        }

        if (profileDto.getName() != null && !profileDto.getName().isBlank()) {
            user.setName(profileDto.getName());
        }

        if (profileDto.getEmail() != null && !profileDto.getEmail().isBlank()) {
            user.setEmail(profileDto.getEmail());
        }

        return userRepository.save(user);
    }
}

